package com.shopflow.service;

import com.shopflow.dto.ProductResponse;
import com.shopflow.dto.ShareLinkResponse;
import com.shopflow.dto.SharedWishlistResponse;
import com.shopflow.exception.ConflictException;
import com.shopflow.exception.NotFoundException;
import com.shopflow.model.Product;
import com.shopflow.model.ShareLink;
import com.shopflow.model.User;
import com.shopflow.model.WishlistItem;
import com.shopflow.repository.ProductRepository;
import com.shopflow.repository.ShareLinkRepository;
import com.shopflow.repository.UserRepository;
import com.shopflow.repository.WishlistItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class WishlistService {

    private final WishlistItemRepository wishlistItemRepository;
    private final ShareLinkRepository shareLinkRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public WishlistService(WishlistItemRepository wishlistItemRepository,
                           ShareLinkRepository shareLinkRepository,
                           ProductRepository productRepository,
                           UserRepository userRepository) {
        this.wishlistItemRepository = wishlistItemRepository;
        this.shareLinkRepository = shareLinkRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> list(String email) {
        User user = requireUser(email);
        return wishlistItemRepository.findByUser(user).stream()
                .map(i -> ProductResponse.from(i.getProduct()))
                .toList();
    }

    @Transactional
    public List<ProductResponse> add(String email, String sku) {
        User user = requireUser(email);
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new NotFoundException("Product not found: " + sku));
        if (wishlistItemRepository.existsByUserAndProductSku(user, sku)) {
            throw new ConflictException("Product already in wishlist: " + sku);
        }
        WishlistItem item = new WishlistItem();
        item.setUser(user);
        item.setProduct(product);
        wishlistItemRepository.save(item);
        return list(email);
    }

    @Transactional
    public List<ProductResponse> remove(String email, String sku) {
        User user = requireUser(email);
        WishlistItem item = wishlistItemRepository.findByUserAndProductSku(user, sku)
                .orElseThrow(() -> new NotFoundException("Product not in wishlist: " + sku));
        wishlistItemRepository.delete(item);
        return list(email);
    }

    @Transactional
    public ShareLinkResponse share(String email) {
        User user = requireUser(email);
        ShareLink link = shareLinkRepository.findByUserAndRevokedFalse(user)
                .orElseGet(() -> {
                    ShareLink created = new ShareLink();
                    created.setUser(user);
                    created.setToken(UUID.randomUUID().toString());
                    created.setRevoked(false);
                    return shareLinkRepository.save(created);
                });
        return new ShareLinkResponse(link.getToken(), "/shared/" + link.getToken());
    }

    @Transactional
    public void revokeShare(String email) {
        User user = requireUser(email);
        ShareLink link = shareLinkRepository.findByUserAndRevokedFalse(user)
                .orElseThrow(() -> new NotFoundException("No active share link"));
        link.setRevoked(true);
        shareLinkRepository.save(link);
    }

    @Transactional(readOnly = true)
    public SharedWishlistResponse getShared(String token) {
        ShareLink link = shareLinkRepository.findByToken(token)
                .filter(l -> !l.isRevoked())
                .orElseThrow(() -> new NotFoundException("Shared wishlist not found"));
        List<ProductResponse> items = wishlistItemRepository.findByUser(link.getUser()).stream()
                .map(i -> ProductResponse.from(i.getProduct()))
                .toList();
        return new SharedWishlistResponse(link.getUser().getEmail(), items);
    }

    private User requireUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }
}
