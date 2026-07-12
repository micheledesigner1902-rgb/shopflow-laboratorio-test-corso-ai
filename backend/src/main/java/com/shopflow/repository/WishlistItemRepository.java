package com.shopflow.repository;

import com.shopflow.model.User;
import com.shopflow.model.WishlistItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WishlistItemRepository extends JpaRepository<WishlistItem, Long> {

    List<WishlistItem> findByUser(User user);

    Optional<WishlistItem> findByUserAndProductSku(User user, String sku);

    boolean existsByUserAndProductSku(User user, String sku);
}
