package com.yash.pcms.dao;

import com.yash.pcms.model.Cart;
import com.yash.pcms.model.User;
import java.util.Optional;

public interface CartDao {
    Cart save(Cart cart);
    Cart update(Cart cart);
    void delete(Cart cart);
    Optional<Cart> findById(Long id);
    Optional<Cart> findByUser(User user);
}
