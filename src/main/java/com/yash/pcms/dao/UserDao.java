package com.yash.pcms.dao;

import com.yash.pcms.model.User;
import java.util.Optional;

public interface UserDao {
    User save(User user);
    User update(User user);
    void delete(User user);
    Optional<User> findById(Long id);
    Optional<User> findByEmail(String email);
}
