package com.yash.pcms.controller;

import java.util.List;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.yash.pcms.model.Product;
import com.yash.pcms.model.User;
import com.yash.pcms.service.ProductService;

/**
 * Controller for handling user-facing product views and dashboard interactions.
 * Displays paginated product listings and individual product details.
 * 
 * @author Ishwar G
 */
@Controller
@RequestMapping("/user")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final ProductService productService;

    /**
     * Constructor for injecting ProductService.
     */
    public UserController(ProductService productService) {
        this.productService= productService;
    }

    /**
     * Displays the user dashboard with paginated product listings.
     */
    @GetMapping("/dashboard")
    public String dashboard(Model model, @RequestParam(value="page", defaultValue="1") int page,
            @RequestParam(value="size", defaultValue="8") int size,
            @RequestParam(value="search", required=false) String search,
            HttpSession session) {
        User u = (User) session.getAttribute("loggedUser");
        if (u == null) return "redirect:/login";
        List<Product> products = productService.list(page, size, search);
        long total = productService.count(search);
        long pages = (total + size - 1) / size;
        model.addAttribute("products", products);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pages);
        model.addAttribute("search", search);
        return "user/dashboard";
    }

    /**
     * Displays details of a specific product by ID.
     */
    @GetMapping("/product/{id}")
    public String viewProduct(@PathVariable Long id, Model model) {
        productService.findById(id).ifPresent(p -> model.addAttribute("product", p));
        return "user/product";
    }
}
