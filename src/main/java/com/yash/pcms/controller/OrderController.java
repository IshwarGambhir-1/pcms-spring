package com.yash.pcms.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.yash.pcms.model.Order;
import com.yash.pcms.model.User;
import com.yash.pcms.service.OrderService;

@Controller
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService= orderService;
    }

    @GetMapping("/checkout")
    public String checkout(Model model, HttpSession session) {
        User u = (User) session.getAttribute("loggedUser");
        if (u == null) return "redirect:/login";
        model.addAttribute("cartUser", u);
        return "order/checkout";
    }

    @PostMapping("/checkout/confirm")
    public String confirmCheckout(HttpSession session, Model model) {
        User u = (User) session.getAttribute("loggedUser");
        if (u == null) return "redirect:/login";
        Order order = orderService.placeOrder(u);
        model.addAttribute("order", order);
        return "order/confirmation";
    }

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
