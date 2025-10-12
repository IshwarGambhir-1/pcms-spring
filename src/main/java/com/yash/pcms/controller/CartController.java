package com.yash.pcms.controller;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.yash.pcms.model.User;
import com.yash.pcms.service.CartService;
import com.yash.pcms.service.ProductService;

/**
 * Controller for managing cart operations such as viewing, adding, updating, and removing items.
 * 
 * @author Ishwar G
 */
@Controller
public class CartController {

    private static final Logger logger = LoggerFactory.getLogger(CartController.class);

    private final CartService cartService;
    private final ProductService productService;

    /**
     * Constructor for injecting CartService and ProductService.
     */
    public CartController(CartService cartService, ProductService productService) {
        this.cartService= cartService;
        this.productService= productService;
    }

    /**
     * Displays the user's cart.
     */
    @GetMapping("/cart")
    public String viewCart(Model model, HttpSession session) {
        User u = (User) session.getAttribute("loggedUser");
        if (u == null) return "redirect:/login";
        model.addAttribute("cart", cartService.getOrCreateCart(u));
        return "cart/view";
    }

    /**
     * Adds a product to the user's cart.
     */
    @PostMapping("/cart/add")
    public String addToCart(@RequestParam("productId") Long productId, @RequestParam("qty") int qty, HttpSession session) {
        User u = (User) session.getAttribute("loggedUser");
        if (u == null) return "redirect:/login";
        cartService.addToCart(u, productId, qty);
        return "redirect:/cart";
    }

    /**
     * Updates the quantity of a cart item.
     */
    @PostMapping("/cart/update")
    public String updateItem(@RequestParam("cartItemId") Long cartItemId, @RequestParam("qty") int qty, HttpSession session) {
        User u = (User) session.getAttribute("loggedUser");
        if (u == null) return "redirect:/login";
        cartService.updateItemQuantity(u, cartItemId, qty);
        return "redirect:/cart";
    }

    /**
     * Removes an item from the user's cart.
     */
    @GetMapping("/cart/remove/{id}")
    public String removeItem(@PathVariable("id") Long cartItemId, HttpSession session) {
        User u = (User) session.getAttribute("loggedUser");
        if (u == null) return "redirect:/login";
        cartService.removeItem(u, cartItemId);
        return "redirect:/cart";
    }
}
