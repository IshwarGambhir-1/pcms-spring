package com.yash.pcms.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.transaction.annotation.Transactional;

import com.yash.pcms.dao.CartDao;
import com.yash.pcms.dao.OrderDao;
import com.yash.pcms.dao.ProductDao;
import com.yash.pcms.model.Cart;
import com.yash.pcms.model.CartItem;
import com.yash.pcms.model.Order;
import com.yash.pcms.model.OrderItem;
import com.yash.pcms.model.Product;
import com.yash.pcms.model.User;
import com.yash.pcms.service.OrderService;

@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderDao orderDao;
    private final CartDao cartDao;
    private final ProductDao productDao;

    public OrderServiceImpl(OrderDao orderDao, CartDao cartDao, ProductDao productDao) {
        this.orderDao= orderDao;
        this.cartDao= cartDao;
        this.productDao= productDao;
    }

    @Override
    public Order placeOrder(User user) {
        Optional<Cart> opt = cartDao.findByUser(user);
        if (!opt.isPresent()) throw new RuntimeException("Cart is empty");
        Cart cart = opt.get();
        if (cart.getCartItems().isEmpty()) throw new RuntimeException("Cart is empty");

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(cart.getTotalAmount());

        for (CartItem ci : cart.getCartItems()) {
            OrderItem oi = new OrderItem();
            oi.setProductName(ci.getProduct().getName());
            oi.setPrice(ci.getProduct().getPrice());
            oi.setQuantity(ci.getQuantity());
            oi.setOrder(order);
            order.getOrderItems().add(oi);

            // reduce stock
            Product p = productDao.findById(ci.getProduct().getId()).orElseThrow(() -> new RuntimeException("Product not found"));
            p.setStock(p.getStock() - ci.getQuantity());
            productDao.update(p);
        }

        Order saved = orderDao.save(order);

        // clear cart
        cart.getCartItems().clear();
        cart.setTotalAmount(null == cart.getTotalAmount() ? java.math.BigDecimal.ZERO : java.math.BigDecimal.ZERO);
        cartDao.update(cart);

        return saved;
    }

    @Override
    public Optional<Order> findById(Long id) {
        return orderDao.findById(id);
    }

    @Override
    public List<Order> findByUser(User user) {
        return orderDao.findByUser(user);
    }

    @Override
    public List<Order> findAll() {
        return orderDao.findAll();
    }
}
