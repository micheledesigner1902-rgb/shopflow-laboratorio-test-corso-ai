package com.shopflow.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderResponse(
        Long id,
        List<Line> items,
        BigDecimal subtotal,
        BigDecimal total,
        boolean discountApplied,
        Instant createdAt
) {

    public record Line(String sku, String name, BigDecimal unitPrice, int quantity) {
    }
}
