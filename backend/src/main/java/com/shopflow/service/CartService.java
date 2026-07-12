package com.shopflow.service;

import com.shopflow.dto.CartItemRequest;
import com.shopflow.dto.CartResponse;
import com.shopflow.exception.NotFoundException;
import com.shopflow.model.CartItem;
import com.shopflow.model.Product;
import com.shopflow.model.User;
import com.shopflow.repository.CartItemRepository;
import com.shopflow.repository.ProductRepository;
import com.shopflow.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public CartService(CartItemRepository cartItemRepository,
                       ProductRepository productRepository,
                       UserRepository userRepository) {
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public CartResponse addItem(String email, CartItemRequest request) {
        User user = requireUser(email);
        Product product = productRepository.findBySku(request.sku())
                .orElseThrow(() -> new NotFoundException("Product not found: " + request.sku()));
        CartItem item = cartItemRepository.findByUserAndProductSku(user, request.sku())
                .orElseGet(() -> {
                    CartItem created = new CartItem();
                    created.setUser(user);
                    created.setProduct(product);
                    return created;
                });
        item.setQuantity(item.getQuantity() + request.quantity());
        cartItemRepository.save(item);
        return getCart(email);
    }

    @Transactional
    public CartResponse removeItem(String email, String sku) {
        User user = requireUser(email);
        CartItem item = cartItemRepository.findByUserAndProductSku(user, sku)
                .orElseThrow(() -> new NotFoundException("Item not in cart: " + sku));
        cartItemRepository.delete(item);
        return getCart(email);
    }

    @Transactional(readOnly = true)
    public CartResponse getCart(String email) {
        User user = requireUser(email);
        List<CartItem> items = cartItemRepository.findByUser(user);
        List<CartResponse.Line> lines = items.stream()
                .map(i -> new CartResponse.Line(
                        i.getProduct().getSku(),
                        i.getProduct().getName(),
                        i.getProduct().getPrice(),
                        i.getQuantity(),
                        i.getProduct().getPrice().multiply(BigDecimal.valueOf(i.getQuantity()))))
                .toList();
        BigDecimal subtotal = lines.stream()
                .map(CartResponse.Line::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new CartResponse(lines, subtotal);
    }

    private User requireUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }
}
