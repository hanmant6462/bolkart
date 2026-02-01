package com.bolkart.service;

import com.bolkart.common.dto.CartDto;

public interface CartService {
    CartDto getCart(String userEmail);
    CartDto addToCart(String userEmail, Long productId, Integer quantity);
    CartDto removeFromCart(String userEmail, Long cartItemId);
    CartDto updateCartItemQuantity(String userEmail, Long cartItemId, Integer quantity);
    void clearCart(String userEmail);
}
