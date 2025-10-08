package com.yash.pcms.dao;

import com.yash.pcms.model.Order;
import com.yash.pcms.model.User;
import java.util.List;
import java.util.Optional;

public interface OrderDao {
    Order save(Order order);
    Optional<Order> findById(Long id);
    List<Order> findByUser(User user);
    List<Order> findAll();
}
