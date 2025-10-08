package com.yash.pcms.controller;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.yash.pcms.model.User;
import com.yash.pcms.service.UserService;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService= userService;
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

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

    @GetMapping("/login")
    public String loginForm(Model model) {
        model.addAttribute("loginRequest", new LoginRequest());
        return "login";
    }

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

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    // simple DTO
    public static class LoginRequest {
        private String email;
        private String password;
        // getters and setters
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}
