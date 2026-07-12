package com.shopflow.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CartItemRequest(
        @NotBlank String sku,
        @Min(1) int quantity
) {
}
