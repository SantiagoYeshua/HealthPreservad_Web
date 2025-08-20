package com.healthpreservad.repository;

import com.healthpreservad.model.PhysicalData;
import com.healthpreservad.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PhysicalDataRepository {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }
    
    public PhysicalData save(PhysicalData physicalData) {
        getCurrentSession().saveOrUpdate(physicalData);
        return physicalData;
    }
    
    public Optional<PhysicalData> findById(Long id) {
        PhysicalData physicalData = getCurrentSession().get(PhysicalData.class, id);
        return Optional.ofNullable(physicalData);
    }
    
    public List<PhysicalData> findByUser(User user) {
        Query<PhysicalData> query = getCurrentSession().createQuery(
            "FROM PhysicalData pd WHERE pd.user = :user ORDER BY pd.date DESC", PhysicalData.class);
        query.setParameter("user", user);
        return query.getResultList();
    }
    
    public List<PhysicalData> findByUserId(Long userId) {
        Query<PhysicalData> query = getCurrentSession().createQuery(
            "FROM PhysicalData pd WHERE pd.user.id = :userId ORDER BY pd.date DESC", PhysicalData.class);
        query.setParameter("userId", userId);
        return query.getResultList();
    }
    
    public List<PhysicalData> findAll() {
        Query<PhysicalData> query = getCurrentSession().createQuery(
            "FROM PhysicalData ORDER BY date DESC", PhysicalData.class);
        return query.getResultList();
    }
    
    public void delete(PhysicalData physicalData) {
        getCurrentSession().delete(physicalData);
    }
    
    public void deleteById(Long id) {
        Optional<PhysicalData> physicalData = findById(id);
        physicalData.ifPresent(this::delete);
    }
}

