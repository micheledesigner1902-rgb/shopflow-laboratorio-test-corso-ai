package com.shopflow.dto;

import java.util.List;

public record SharedWishlistResponse(String owner, List<ProductResponse> items) {
}
