package com.healthpreservad.repository;

import com.healthpreservad.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }
    
    public User save(User user) {
        getCurrentSession().saveOrUpdate(user);
        return user;
    }
    
    public Optional<User> findById(Long id) {
        User user = getCurrentSession().get(User.class, id);
        return Optional.ofNullable(user);
    }
    
    public Optional<User> findByEmail(String email) {
        Query<User> query = getCurrentSession().createQuery(
            "FROM User u WHERE u.email = :email", User.class);
        query.setParameter("email", email);
        
        List<User> users = query.getResultList();
        return users.isEmpty() ? Optional.empty() : Optional.of(users.get(0));
    }
    
    public List<User> findAll() {
        Query<User> query = getCurrentSession().createQuery("FROM User", User.class);
        return query.getResultList();
    }
    
    public void delete(User user) {
        getCurrentSession().delete(user);
    }
    
    public void deleteById(Long id) {
        Optional<User> user = findById(id);
        user.ifPresent(this::delete);
    }
    
    public boolean existsByEmail(String email) {
        Query<Long> query = getCurrentSession().createQuery(
            "SELECT COUNT(u) FROM User u WHERE u.email = :email", Long.class);
        query.setParameter("email", email);
        return query.getSingleResult() > 0;
    }
}

