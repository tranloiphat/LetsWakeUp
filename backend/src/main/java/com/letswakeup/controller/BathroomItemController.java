package com.letswakeup.controller;

import com.letswakeup.dto.ApiResponse;
import com.letswakeup.dto.BathroomItemResponse;
import com.letswakeup.dto.CreateBathroomItemRequest;
import com.letswakeup.dto.UpdateBathroomItemRequest;
import com.letswakeup.service.BathroomItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/items")
@Tag(name = "Bathroom Items", description = "Quản lý danh sách món đồ nhà vệ sinh trên vòng quay")
public class BathroomItemController {

    private final BathroomItemService itemService;

    public BathroomItemController(BathroomItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    @Operation(summary = "Lấy danh sách món đồ (mặc định trả tất cả chưa xóa; truyền activeOnly=true cho vòng quay)")
    public ResponseEntity<ApiResponse<List<BathroomItemResponse>>> getAll(
            @RequestParam(defaultValue = "false") boolean activeOnly
    ) {
        return ResponseEntity.ok(ApiResponse.ok(itemService.getAll(activeOnly)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Xem chi tiết một món đồ")
    public ResponseEntity<ApiResponse<BathroomItemResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(itemService.getById(id)));
    }

    @PostMapping
    @Operation(summary = "Thêm món đồ mới")
    public ResponseEntity<ApiResponse<BathroomItemResponse>> create(
            @Valid @RequestBody CreateBathroomItemRequest request
    ) {
        BathroomItemResponse created = itemService.create(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Tạo món đồ thành công.", created));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Cập nhật thông tin món đồ")
    public ResponseEntity<ApiResponse<BathroomItemResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateBathroomItemRequest request
    ) {
        BathroomItemResponse updated = itemService.update(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật món đồ thành công.", updated));
    }

    @PatchMapping("/{id}/toggle")
    @Operation(summary = "Bật hoặc tắt nhanh món đồ trên vòng quay")
    public ResponseEntity<ApiResponse<BathroomItemResponse>> toggleActive(@PathVariable Long id) {
        BathroomItemResponse toggled = itemService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok("Đã đổi trạng thái món đồ.", toggled));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Xóa mềm món đồ")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        itemService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Đã xóa món đồ.", null));
    }
}
