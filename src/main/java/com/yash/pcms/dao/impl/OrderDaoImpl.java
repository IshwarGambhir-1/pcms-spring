package com.yash.pcms.dao.impl;

import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.yash.pcms.dao.OrderDao;
import com.yash.pcms.model.Order;
import com.yash.pcms.model.User;

public class OrderDaoImpl implements OrderDao {

    private final SessionFactory sessionFactory;

    public OrderDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory= sessionFactory;
    }

    @Override
    public Order save(Order order) {
        Session s = sessionFactory.getCurrentSession();
        s.save(order);
        return order;
    }

    @Override
    public Optional<Order> findById(Long id) {
        Session s = sessionFactory.getCurrentSession();
        return Optional.ofNullable(s.get(Order.class, id));
    }

    @Override
    public List<Order> findByUser(User user) {
        Session s = sessionFactory.getCurrentSession();
        Query<Order> q = s.createQuery("from Order o where o.user.id = :uid order by o.orderDate desc", Order.class);
        q.setParameter("uid", user.getId());
        return q.list();
    }

    @Override
    public List<Order> findAll() {
        Session s = sessionFactory.getCurrentSession();
        return s.createQuery("from Order o order by o.orderDate desc", Order.class).list();
    }
}
