package com.vanaspati.authservice.service;

import com.vanaspati.authservice.entity.CartItem;

import java.util.List;

public interface CartService {
    String addToCart(CartItem cartItem);
    List<CartItem> getCartItems(Long buyerId);
    String updateQuantity(Long cartItemId, int quantity);
    String removeCartItem(Long cartItemId);
}
