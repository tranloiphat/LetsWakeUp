package com.letswakeup.service;

import com.letswakeup.dto.BathroomItemResponse;
import com.letswakeup.dto.CreateBathroomItemRequest;
import com.letswakeup.dto.UpdateBathroomItemRequest;
import com.letswakeup.entity.BathroomItem;
import com.letswakeup.entity.User;
import com.letswakeup.exception.BusinessException;
import com.letswakeup.exception.ErrorCode;
import com.letswakeup.repository.BathroomItemRepository;
import com.letswakeup.repository.UserRepository;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class BathroomItemService {

    // Phase 1–4 dùng user mặc định (id = 1); sang Phase 5 sẽ lấy từ JWT token
    private static final Long DEFAULT_USER_ID = 1L;
    private static final long MIN_ACTIVE_ITEMS = 2;
    private static final long MAX_ITEMS_PER_USER = 20;

    private final BathroomItemRepository itemRepository;
    private final UserRepository userRepository;

    public BathroomItemService(BathroomItemRepository itemRepository, UserRepository userRepository) {
        this.itemRepository = itemRepository;
        this.userRepository = userRepository;
    }

    public List<BathroomItemResponse> getAll(boolean activeOnly) {
        List<BathroomItem> items = activeOnly
                ? itemRepository.findAllByUserIdAndActiveTrueAndDeletedAtIsNullOrderByCreatedAtAsc(DEFAULT_USER_ID)
                : itemRepository.findAllByUserIdAndDeletedAtIsNullOrderByCreatedAtAsc(DEFAULT_USER_ID);

        return items.stream()
                .map(BathroomItemResponse::from)
                .toList();
    }

    public BathroomItemResponse getById(Long id) {
        BathroomItem item = findActiveRecordOrThrow(id);
        return BathroomItemResponse.from(item);
    }

    @Transactional
    public BathroomItemResponse create(CreateBathroomItemRequest request) {
        String normalizedName = request.name().trim();

        // BR-02: Tối đa 20 món đồ chưa xóa
        long totalItems = itemRepository.countByUserIdAndDeletedAtIsNull(DEFAULT_USER_ID);
        if (totalItems >= MAX_ITEMS_PER_USER) {
            throw new BusinessException(
                    ErrorCode.MAX_ITEMS_LIMIT_REACHED,
                    "Mỗi người dùng chỉ được tạo tối đa " + MAX_ITEMS_PER_USER + " món đồ."
            );
        }

        // BR-03: Không trùng tên (không phân biệt hoa/thường)
        if (itemRepository.existsByUserIdAndNameIgnoreCaseAndDeletedAtIsNull(DEFAULT_USER_ID, normalizedName)) {
            throw new BusinessException(
                    ErrorCode.DUPLICATE_ITEM_NAME,
                    "Món đồ '" + normalizedName + "' đã tồn tại."
            );
        }

        User owner = userRepository.findById(DEFAULT_USER_ID)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.DEFAULT_USER_NOT_FOUND,
                        "Không tìm thấy người dùng mặc định trong hệ thống."
                ));

        BathroomItem newItem = new BathroomItem(
                owner,
                normalizedName,
                normalizeOptional(request.promptHint()),
                normalizeOptional(request.iconKey())
        );

        BathroomItem saved = itemRepository.save(newItem);
        return BathroomItemResponse.from(saved);
    }

    @Transactional
    public BathroomItemResponse update(Long id, UpdateBathroomItemRequest request) {
        BathroomItem item = findActiveRecordOrThrow(id);
        String normalizedName = request.name().trim();

        // BR-03: Không trùng tên với món đồ KHÁC
        if (itemRepository.existsByUserIdAndNameIgnoreCaseAndDeletedAtIsNullAndIdNot(
                DEFAULT_USER_ID, normalizedName, id)) {
            throw new BusinessException(
                    ErrorCode.DUPLICATE_ITEM_NAME,
                    "Món đồ '" + normalizedName + "' đã tồn tại."
            );
        }

        // BR-01: Nếu tắt món đang bật -> đảm bảo vẫn còn >= 2 món đang bật
        if (item.isActive() && !request.active()) {
            ensureMinimumActiveItemsAfterDeactivation();
        }

        item.setName(normalizedName);
        item.setPromptHint(normalizeOptional(request.promptHint()));
        item.setIconKey(normalizeOptional(request.iconKey()));
        item.setActive(request.active());

        return BathroomItemResponse.from(itemRepository.save(item));
    }

    @Transactional
    public BathroomItemResponse toggleActive(Long id) {
        BathroomItem item = findActiveRecordOrThrow(id);

        if (item.isActive()) {
            ensureMinimumActiveItemsAfterDeactivation();
        }

        item.setActive(!item.isActive());
        return BathroomItemResponse.from(itemRepository.save(item));
    }

    @Transactional
    public void delete(Long id) {
        BathroomItem item = findActiveRecordOrThrow(id);

        // BR-01: Nếu xóa món đang bật -> đảm bảo vẫn còn >= 2 món đang bật
        if (item.isActive()) {
            ensureMinimumActiveItemsAfterDeactivation();
        }

        // BR-05: Xóa mềm bằng deleted_at để giữ toàn vẹn lịch sử wake_up_logs
        item.setActive(false);
        item.setDeletedAt(LocalDateTime.now(ZoneOffset.UTC));
        itemRepository.save(item);
    }

    private BathroomItem findActiveRecordOrThrow(Long id) {
        return itemRepository.findByIdAndUserIdAndDeletedAtIsNull(id, DEFAULT_USER_ID)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.ITEM_NOT_FOUND,
                        "Không tìm thấy món đồ với id = " + id
                ));
    }

    private void ensureMinimumActiveItemsAfterDeactivation() {
        long activeCount = itemRepository.countByUserIdAndActiveTrueAndDeletedAtIsNull(DEFAULT_USER_ID);
        if (activeCount <= MIN_ACTIVE_ITEMS) {
            throw new BusinessException(
                    ErrorCode.MINIMUM_ACTIVE_ITEMS_REQUIRED,
                    "Cần giữ ít nhất " + MIN_ACTIVE_ITEMS + " món đồ đang bật để vòng quay hoạt động."
            );
        }
    }

    private String normalizeOptional(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
