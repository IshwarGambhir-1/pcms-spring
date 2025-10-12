package com.yash.pcms.controller;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.yash.pcms.model.User;
import com.yash.pcms.service.UserService;

/**
 * Controller for handling user authentication: registration, login, and logout.
 * 
 * @author Ishwar G
 */
@Controller
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final UserService userService;

    /**
     * Constructor for injecting UserService.
     */
    public AuthController(UserService userService) {
        this.userService= userService;
    }

    /**
     * Displays the registration form.
     */
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    /**
     * Handles registration form submission.
     */
    @PostMapping("/register")
    public String registerSubmit(@Valid @ModelAttribute("user") User user,
                                 BindingResult br,
                                 Model model) {
        if (br.hasErrors()) {
            return "register";
        }

        // Respect role sent from the form; default to USER if missing or blank
        String selectedRole = user.getRole();
        if (selectedRole == null || selectedRole.trim().isEmpty()) {
            user.setRole("USER");
        } else {
            user.setRole(selectedRole.trim().toUpperCase());
        }

        userService.register(user);
        model.addAttribute("message", "Registration successful. Please login.");
        return "login";
    }

    /**
     * Displays the login form.
     */
    @GetMapping("/login")
    public String loginForm(Model model) {
        model.addAttribute("loginRequest", new LoginRequest());
        return "login";
    }

    /**
     * Handles login form submission and redirects based on user role.
     */
    @PostMapping("/login")
    public String loginSubmit(@ModelAttribute("loginRequest") LoginRequest req, Model model, HttpSession session) {
        return userService.login(req.getEmail(), req.getPassword())
                .map(user -> {
                    session.setAttribute("loggedUser", user);
                    if ("ADMIN".equals(user.getRole())) return "redirect:/admin/dashboard";
                    return "redirect:/user/dashboard";
                }).orElseGet(() -> {
                    model.addAttribute("error", "Invalid credentials");
                    return "login";
                });
    }

    /**
     * Logs out the current user and invalidates the session.
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    /**
     * Simple DTO for login form data.
     */
    public static class LoginRequest {
        private String email;
        private String password;

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}
