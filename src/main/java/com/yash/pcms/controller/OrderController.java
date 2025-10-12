package com.yash.pcms.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.yash.pcms.model.Order;
import com.yash.pcms.model.User;
import com.yash.pcms.service.OrderService;

/**
 * Controller for handling order-related operations such as checkout and viewing orders.
 * 
 * @author Ishwar G
 */
@Controller
public class OrderController {

    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

    private final OrderService orderService;

    /**
     * Constructor for injecting OrderService.
     */
    public OrderController(OrderService orderService) {
        this.orderService= orderService;
    }

    /**
     * Displays the checkout page for the logged-in user.
     */
    @GetMapping("/checkout")
    public String checkout(Model model, HttpSession session) {
        User u = (User) session.getAttribute("loggedUser");
        if (u == null) return "redirect:/login";
        model.addAttribute("cartUser", u);
        return "order/checkout";
    }

    /**
     * Confirms the checkout and places the order.
     */
    @PostMapping("/checkout/confirm")
    public String confirmCheckout(HttpSession session, Model model) {
        User u = (User) session.getAttribute("loggedUser");
        if (u == null) return "redirect:/login";
        Order order = orderService.placeOrder(u);
        model.addAttribute("order", order);
        return "order/confirmation";
    }

    /**
     * Displays the list of orders for the logged-in user or all orders for admin.
     */
    @GetMapping("/orders")
    public String orders(Model model, HttpSession session) {
        User u = (User) session.getAttribute("loggedUser");
        if (u == null) return "redirect:/login";
        if ("ADMIN".equals(u.getRole())) {
            List<Order> all = orderService.findAll();
            model.addAttribute("orders", all);
            return "order/adminOrders";
        } else {
            model.addAttribute("orders", orderService.findByUser(u));
            return "order/list";
        }
    }
}
