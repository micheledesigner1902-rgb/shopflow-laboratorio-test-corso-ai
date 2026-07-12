package com.shopflow.controller;

import com.shopflow.dto.SharedWishlistResponse;
import com.shopflow.service.WishlistService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/shared")
public class SharedWishlistController {

    private final WishlistService wishlistService;

    public SharedWishlistController(WishlistService wishlistService) {
        this.wishlistService = wishlistService;
    }

    @GetMapping("/{token}")
    public SharedWishlistResponse getShared(@PathVariable String token) {
        return wishlistService.getShared(token);
    }
}
