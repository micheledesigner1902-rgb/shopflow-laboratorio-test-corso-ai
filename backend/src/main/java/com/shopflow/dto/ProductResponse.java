package com.shopflow.dto;

import com.shopflow.model.Product;

import java.math.BigDecimal;

public record ProductResponse(String sku, String name, BigDecimal price, int stock, double rating) {

    public static ProductResponse from(Product p) {
        return new ProductResponse(p.getSku(), p.getName(), p.getPrice(), p.getStock(), p.getRating());
    }
}
