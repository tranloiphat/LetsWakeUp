package com.letswakeup.dto;

import com.letswakeup.entity.BathroomItem;
import java.time.LocalDateTime;

public record BathroomItemResponse(
        Long id,
        String name,
        String promptHint,
        String iconKey,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static BathroomItemResponse from(BathroomItem item) {
        return new BathroomItemResponse(
                item.getId(),
                item.getName(),
                item.getPromptHint(),
                item.getIconKey(),
                item.isActive(),
                item.getCreatedAt(),
                item.getUpdatedAt()
        );
    }
}
