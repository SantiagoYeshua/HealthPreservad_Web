package com.healthpreservad.repository;

import com.healthpreservad.model.FoodIntake;
import com.healthpreservad.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class FoodIntakeRepository {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }
    
    public FoodIntake save(FoodIntake foodIntake) {
        getCurrentSession().saveOrUpdate(foodIntake);
        return foodIntake;
    }
    
    public Optional<FoodIntake> findById(Long id) {
        FoodIntake foodIntake = getCurrentSession().get(FoodIntake.class, id);
        return Optional.ofNullable(foodIntake);
    }
    
    public List<FoodIntake> findByUser(User user) {
        Query<FoodIntake> query = getCurrentSession().createQuery(
            "FROM FoodIntake fi WHERE fi.user = :user ORDER BY fi.date DESC", FoodIntake.class);
        query.setParameter("user", user);
        return query.getResultList();
    }
    
    public List<FoodIntake> findByUserId(Long userId) {
        Query<FoodIntake> query = getCurrentSession().createQuery(
            "FROM FoodIntake fi WHERE fi.user.id = :userId ORDER BY fi.date DESC", FoodIntake.class);
        query.setParameter("userId", userId);
        return query.getResultList();
    }
    
    public List<FoodIntake> findAll() {
        Query<FoodIntake> query = getCurrentSession().createQuery(
            "FROM FoodIntake ORDER BY date DESC", FoodIntake.class);
        return query.getResultList();
    }
    
    public void delete(FoodIntake foodIntake) {
        getCurrentSession().delete(foodIntake);
    }
    
    public void deleteById(Long id) {
        Optional<FoodIntake> foodIntake = findById(id);
        foodIntake.ifPresent(this::delete);
    }
}

