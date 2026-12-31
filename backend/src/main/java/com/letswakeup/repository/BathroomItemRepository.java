package com.letswakeup.repository;

import com.letswakeup.entity.BathroomItem;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BathroomItemRepository extends JpaRepository<BathroomItem, Long> {

    List<BathroomItem> findAllByUserIdAndDeletedAtIsNullOrderByCreatedAtAsc(Long userId);

    List<BathroomItem> findAllByUserIdAndActiveTrueAndDeletedAtIsNullOrderByCreatedAtAsc(Long userId);

    Optional<BathroomItem> findByIdAndUserIdAndDeletedAtIsNull(Long id, Long userId);

    boolean existsByUserIdAndNameIgnoreCaseAndDeletedAtIsNull(Long userId, String name);

    boolean existsByUserIdAndNameIgnoreCaseAndDeletedAtIsNullAndIdNot(Long userId, String name, Long id);

    long countByUserIdAndDeletedAtIsNull(Long userId);

    long countByUserIdAndActiveTrueAndDeletedAtIsNull(Long userId);
}
