package com.yash.pcms.service.impl;

import java.util.Optional;

import org.hibernate.SessionFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import com.yash.pcms.dao.UserDao;
import com.yash.pcms.model.User;
import com.yash.pcms.service.UserService;

@Transactional
public class UserServiceImpl implements UserService {

    private final UserDao userDao;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserDao userDao, BCryptPasswordEncoder passwordEncoder) {
        this.userDao= userDao;
        this.passwordEncoder= passwordEncoder;
    }

    @Override
    public User register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (user.getRole() == null) user.setRole("USER");
        return userDao.save(user);
    }

    @Override
    public Optional<User> login(String email, String rawPassword) {
        Optional<User> opt = userDao.findByEmail(email);
        if (opt.isPresent()) {
            User u = opt.get();
            if (passwordEncoder.matches(rawPassword, u.getPassword())) {
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userDao.findByEmail(email);
    }

    @Override
    public Optional<User> findById(Long id) {
        return userDao.findById(id);
    }
}
