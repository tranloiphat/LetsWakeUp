package com.letswakeup.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateBathroomItemRequest(
        @NotBlank(message = "Tên món đồ không được để trống.")
        @Size(min = 2, max = 100, message = "Tên món đồ phải dài từ 2 đến 100 ký tự.")
        String name,

        @Size(max = 255, message = "Gợi ý mô tả cho AI tối đa 255 ký tự.")
        String promptHint,

        @Size(max = 50, message = "Mã icon tối đa 50 ký tự.")
        String iconKey,

        @NotNull(message = "Trạng thái active không được để trống.")
        Boolean active
) {
}
