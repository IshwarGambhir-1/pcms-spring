package com.yash.pcms.dao.impl;

import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.yash.pcms.dao.CartDao;
import com.yash.pcms.model.Cart;
import com.yash.pcms.model.User;

public class CartDaoImpl implements CartDao {

    private final SessionFactory sessionFactory;

    public CartDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory= sessionFactory;
    }

    @Override
    public Cart save(Cart cart) {
        Session s = sessionFactory.getCurrentSession();
        s.save(cart);
        return cart;
    }

    @Override
    public Cart update(Cart cart) {
        Session s = sessionFactory.getCurrentSession();
        s.update(cart);
        return cart;
    }

    @Override
    public void delete(Cart cart) {
        Session s = sessionFactory.getCurrentSession();
        s.delete(cart);
    }

    @Override
    public Optional<Cart> findById(Long id) {
        Session s = sessionFactory.getCurrentSession();
        return Optional.ofNullable(s.get(Cart.class, id));
    }

    @Override
    public Optional<Cart> findByUser(User user) {
        Session s = sessionFactory.getCurrentSession();
        Query<Cart> q = s.createQuery("from Cart c where c.user.id = :uid", Cart.class);
        q.setParameter("uid", user.getId());
        return q.uniqueResultOptional();
    }
}
