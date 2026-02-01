package com.bolkart.api.controller;

import com.bolkart.common.dto.ApiResponse;
import com.bolkart.common.dto.CartDto;
import com.bolkart.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<ApiResponse<CartDto>> getCart(Authentication authentication) {
        return ResponseEntity.ok(ApiResponse.success(cartService.getCart(authentication.getName()), "Cart fetched successfully"));
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<CartDto>> addToCart(
            Authentication authentication,
            @RequestParam Long productId,
            @RequestParam Integer quantity
    ) {
        return ResponseEntity.ok(ApiResponse.success(cartService.addToCart(authentication.getName(), productId, quantity), "Item added to cart"));
    }

    @DeleteMapping("/remove/{cartItemId}")
    public ResponseEntity<ApiResponse<CartDto>> removeFromCart(
            Authentication authentication,
            @PathVariable Long cartItemId
    ) {
        return ResponseEntity.ok(ApiResponse.success(cartService.removeFromCart(authentication.getName(), cartItemId), "Item removed from cart"));
    }

    @PutMapping("/update/{cartItemId}")
    public ResponseEntity<ApiResponse<CartDto>> updateCartItemQuantity(
            Authentication authentication,
            @PathVariable Long cartItemId,
            @RequestParam Integer quantity
    ) {
        return ResponseEntity.ok(ApiResponse.success(cartService.updateCartItemQuantity(authentication.getName(), cartItemId, quantity), "Cart updated"));
    }

    @DeleteMapping("/clear")
    public ResponseEntity<ApiResponse<String>> clearCart(Authentication authentication) {
        cartService.clearCart(authentication.getName());
        return ResponseEntity.ok(ApiResponse.success("Cart cleared", "Cart cleared successfully"));
    }
}
