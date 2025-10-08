package com.yash.pcms.service;

import com.yash.pcms.model.Cart;
import com.yash.pcms.model.User;
import java.util.Optional;

public interface CartService {
    Cart getOrCreateCart(User user);
    Cart addToCart(User user, Long productId, int qty);
    Cart updateItemQuantity(User user, Long cartItemId, int qty);
    Cart removeItem(User user, Long cartItemId);
    void clearCart(User user);
    Optional<Cart> findByUser(User user);
}
