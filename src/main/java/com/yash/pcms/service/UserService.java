package com.yash.pcms.service;

import com.yash.pcms.model.User;
import java.util.Optional;

public interface UserService {
    User register(User user);
    Optional<User> login(String email, String rawPassword);
    Optional<User> findByEmail(String email);
    Optional<User> findById(Long id);
}
