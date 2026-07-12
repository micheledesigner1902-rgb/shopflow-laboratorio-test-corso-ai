package com.shopflow.repository;

import com.shopflow.model.CartItem;
import com.shopflow.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    List<CartItem> findByUser(User user);

    Optional<CartItem> findByUserAndProductSku(User user, String sku);

    void deleteByUser(User user);
}
