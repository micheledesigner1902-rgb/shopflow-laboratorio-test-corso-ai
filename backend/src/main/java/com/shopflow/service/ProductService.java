package com.shopflow.service;

import com.shopflow.dto.ProductResponse;
import com.shopflow.exception.NotFoundException;
import com.shopflow.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponse> search(String q, BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.search(q, minPrice, maxPrice).stream()
                .map(ProductResponse::from)
                .toList();
    }

    public ProductResponse getBySku(String sku) {
        return productRepository.findBySku(sku)
                .map(ProductResponse::from)
                .orElseThrow(() -> new NotFoundException("Product not found: " + sku));
    }
}
