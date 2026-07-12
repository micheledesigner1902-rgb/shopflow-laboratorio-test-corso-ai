package com.shopflow.controller;

import com.shopflow.dto.ProductResponse;
import com.shopflow.dto.ShareLinkResponse;
import com.shopflow.dto.WishlistAddRequest;
import com.shopflow.service.WishlistService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/wishlist")
public class WishlistController {

    private final WishlistService wishlistService;

    public WishlistController(WishlistService wishlistService) {
        this.wishlistService = wishlistService;
    }

    @GetMapping
    public List<ProductResponse> list(Authentication authentication) {
        return wishlistService.list(authentication.getName());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public List<ProductResponse> add(Authentication authentication,
                                     @Valid @RequestBody WishlistAddRequest request) {
        return wishlistService.add(authentication.getName(), request.sku());
    }

    @DeleteMapping("/{sku}")
    public List<ProductResponse> remove(Authentication authentication, @PathVariable String sku) {
        return wishlistService.remove(authentication.getName(), sku);
    }

    @PostMapping("/share")
    @ResponseStatus(HttpStatus.CREATED)
    public ShareLinkResponse share(Authentication authentication) {
        return wishlistService.share(authentication.getName());
    }

    @DeleteMapping("/share")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void revokeShare(Authentication authentication) {
        wishlistService.revokeShare(authentication.getName());
    }
}
