package com.vanaspati.authservice.controller;

import com.vanaspati.authservice.entity.CartItem;
import com.vanaspati.authservice.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public Map<String, String> addToCart(@RequestBody CartItem cartItem) {
        return Map.of("message", cartService.addToCart(cartItem));
    }

    @GetMapping("/view/{buyerId}")
    public List<CartItem> viewCart(@PathVariable Long buyerId) {
        return cartService.getCartItems(buyerId);
    }

    @PutMapping("/update/{cartItemId}")
    public Map<String, String> updateQuantity(@PathVariable Long cartItemId, @RequestBody Map<String, Integer> body) {
        int quantity = body.get("quantity");
        return Map.of("message", cartService.updateQuantity(cartItemId, quantity));
    }

    @DeleteMapping("/delete/{cartItemId}")
    public Map<String, String> deleteCartItem(@PathVariable Long cartItemId) {
        return Map.of("message", cartService.removeCartItem(cartItemId));
    }
}
