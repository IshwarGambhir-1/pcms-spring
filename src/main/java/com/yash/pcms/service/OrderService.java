package com.yash.pcms.service;

import com.yash.pcms.model.Order;
import com.yash.pcms.model.User;
import java.util.List;
import java.util.Optional;

public interface OrderService {
    Order placeOrder(User user);
    Optional<Order> findById(Long id);
    List<Order> findByUser(User user);
    List<Order> findAll();
}
