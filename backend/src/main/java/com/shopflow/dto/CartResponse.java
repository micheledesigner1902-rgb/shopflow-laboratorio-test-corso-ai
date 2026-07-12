package com.shopflow.dto;

import java.math.BigDecimal;
import java.util.List;

public record CartResponse(List<Line> items, BigDecimal subtotal) {

    public record Line(String sku, String name, BigDecimal unitPrice, int quantity, BigDecimal lineTotal) {
    }
}
