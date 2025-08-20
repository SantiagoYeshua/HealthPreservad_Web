package com.healthpreservad.repository;

import com.healthpreservad.model.Activity;
import com.healthpreservad.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ActivityRepository {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }
    
    public Activity save(Activity activity) {
        getCurrentSession().saveOrUpdate(activity);
        return activity;
    }
    
    public Optional<Activity> findById(Long id) {
        Activity activity = getCurrentSession().get(Activity.class, id);
        return Optional.ofNullable(activity);
    }
    
    public List<Activity> findByUser(User user) {
        Query<Activity> query = getCurrentSession().createQuery(
            "FROM Activity a WHERE a.user = :user ORDER BY a.date DESC", Activity.class);
        query.setParameter("user", user);
        return query.getResultList();
    }
    
    public List<Activity> findByUserId(Long userId) {
        Query<Activity> query = getCurrentSession().createQuery(
            "FROM Activity a WHERE a.user.id = :userId ORDER BY a.date DESC", Activity.class);
        query.setParameter("userId", userId);
        return query.getResultList();
    }
    
    public List<Activity> findAll() {
        Query<Activity> query = getCurrentSession().createQuery(
            "FROM Activity ORDER BY date DESC", Activity.class);
        return query.getResultList();
    }
    
    public void delete(Activity activity) {
        getCurrentSession().delete(activity);
    }
    
    public void deleteById(Long id) {
        Optional<Activity> activity = findById(id);
        activity.ifPresent(this::delete);
    }
}

