package com.yash.pcms.dao.impl;

import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.yash.pcms.dao.UserDao;
import com.yash.pcms.model.User;

public class UserDaoImpl implements UserDao {

    private final SessionFactory sessionFactory;

    public UserDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory= sessionFactory;
    }

    @Override
    public User save(User user) {
        Session s = sessionFactory.getCurrentSession();
        s.save(user);
        return user;
    }

    @Override
    public User update(User user) {
        Session s = sessionFactory.getCurrentSession();
        s.update(user);
        return user;
    }

    @Override
    public void delete(User user) {
        Session s = sessionFactory.getCurrentSession();
        s.delete(user);
    }

    @Override
    public Optional<User> findById(Long id) {
        Session s = sessionFactory.getCurrentSession();
        return Optional.ofNullable(s.get(User.class, id));
    }

    @Override
    public Optional<User> findByEmail(String email) {
        Session s = sessionFactory.getCurrentSession();
        Query<User> q = s.createQuery("from User where email = :e", User.class);
        q.setParameter("e", email);
        return q.uniqueResultOptional();
    }
}
