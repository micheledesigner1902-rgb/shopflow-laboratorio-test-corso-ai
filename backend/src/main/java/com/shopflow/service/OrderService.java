package com.shopflow.service;

import com.shopflow.dto.OrderResponse;
import com.shopflow.exception.BadRequestException;
import com.shopflow.exception.NotFoundException;
import com.shopflow.exception.UnprocessableEntityException;
import com.shopflow.model.CartItem;
import com.shopflow.model.Order;
import com.shopflow.model.OrderItem;
import com.shopflow.model.Product;
import com.shopflow.model.User;
import com.shopflow.repository.CartItemRepository;
import com.shopflow.repository.OrderRepository;
import com.shopflow.repository.ProductRepository;
import com.shopflow.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository,
                        CartItemRepository cartItemRepository,
                        ProductRepository productRepository,
                        UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public OrderResponse checkout(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found"));
        List<CartItem> cartItems = cartItemRepository.findByUser(user);
        if (cartItems.isEmpty()) {
            throw new BadRequestException("Cart is empty");
        }
        for (CartItem cartItem : cartItems) {
            if (cartItem.getQuantity() > cartItem.getProduct().getStock()) {
                throw new UnprocessableEntityException(
                        "Insufficient stock for " + cartItem.getProduct().getSku());
            }
        }
        BigDecimal subtotal = cartItems.stream()
                .map(i -> i.getProduct().getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = applyDiscount(subtotal);

        Order order = new Order();
        order.setUser(user);
        order.setSubtotal(subtotal);
        order.setTotal(total);
        order.setDiscountApplied(total.compareTo(subtotal) < 0);
        order.setCreatedAt(Instant.now());
        for (CartItem cartItem : cartItems) {
            Product product = cartItem.getProduct();
            product.setStock(product.getStock() - cartItem.getQuantity());
            productRepository.save(product);
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setUnitPrice(product.getPrice());
            order.getItems().add(orderItem);
        }
        Order saved = orderRepository.save(order);
        cartItemRepository.deleteByUser(user);
        return toResponse(saved);
    }

    BigDecimal applyDiscount(BigDecimal a) {
        BigDecimal x = a;
        if (a != null) {
            BigDecimal b = new BigDecimal("100.00");
            if (a.compareTo(b) > 0) {
                if (a.compareTo(BigDecimal.ZERO) > 0) {
                    BigDecimal c = a.multiply(new BigDecimal("0.10"));
                    if (c != null) {
                        x = a.subtract(c);
                        x = x.setScale(2, RoundingMode.HALF_UP);
                    } else {
                        x = a;
                    }
                } else {
                    x = a;
                }
            } else {
                if (a.compareTo(b) == 0) {
                    x = a;
                } else {
                    if (a.compareTo(b) < 0) {
                        x = a;
                    }
                }
            }
        }
        return x;
    }

    private OrderResponse toResponse(Order order) {
        List<OrderResponse.Line> lines = order.getItems().stream()
                .map(i -> new OrderResponse.Line(
                        i.getProduct().getSku(),
                        i.getProduct().getName(),
                        i.getUnitPrice(),
                        i.getQuantity()))
                .toList();
        return new OrderResponse(order.getId(), lines, order.getSubtotal(), order.getTotal(),
                order.isDiscountApplied(), order.getCreatedAt());
    }
}
