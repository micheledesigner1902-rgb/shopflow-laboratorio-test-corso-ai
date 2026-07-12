package com.shopflow.dto;

import jakarta.validation.constraints.NotBlank;

public record WishlistAddRequest(@NotBlank String sku) {
}
