package com.vanaspati.authservice.serviceIMPL;

import com.vanaspati.authservice.entity.CartItem;
import com.vanaspati.authservice.repository.CartRepository;
import com.vanaspati.authservice.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;

    @Override
    public String addToCart(CartItem cartItem) {
        cartRepository.save(cartItem);
        return "Item added to cart successfully!";
    }

    @Override
    public List<CartItem> getCartItems(Long buyerId) {
        return cartRepository.findByBuyerId(buyerId);
    }

    @Override
    public String updateQuantity(Long cartItemId, int quantity) {
        CartItem item = cartRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart Item not found"));
        item.setQuantity(quantity);
        cartRepository.save(item);
        return "Quantity updated!";
    }

    @Override
    public String removeCartItem(Long cartItemId) {
        cartRepository.deleteById(cartItemId);
        return "Item removed from cart!";
    }
}
