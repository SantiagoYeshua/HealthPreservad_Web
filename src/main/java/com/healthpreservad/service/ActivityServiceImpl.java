package com.healthpreservad.service;

import com.healthpreservad.model.Activity;
import com.healthpreservad.model.User;
import com.healthpreservad.repository.ActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementação do serviço de atividades.
 * Segue os princípios SOLID:
 * - SRP: Responsável apenas por operações de atividades
 * - OCP: Aberto para extensão através da interface
 * - LSP: Pode ser substituído por qualquer implementação de ActivityService
 * - ISP: Interface específica para operações de atividades
 * - DIP: Depende da abstração ActivityRepository, não da implementação
 */
@Service
@Transactional
public class ActivityServiceImpl implements ActivityService {
    
    private final ActivityRepository activityRepository;
    
    @Autowired
    public ActivityServiceImpl(ActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }
    
    @Override
    public Activity saveActivity(Activity activity) {
        if (activity == null) {
            throw new IllegalArgumentException("Atividade não pode ser nula");
        }
        
        if (activity.getUser() == null) {
            throw new IllegalArgumentException("Usuário é obrigatório para atividade");
        }
        
        return activityRepository.save(activity);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Activity> findActivityById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return activityRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Activity> findActivitiesByUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("Usuário não pode ser nulo");
        }
        return activityRepository.findByUser(user);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Activity> findActivitiesByUserId(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("ID do usuário não pode ser nulo");
        }
        return activityRepository.findByUserId(userId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Activity> findAllActivities() {
        return activityRepository.findAll();
    }
    
    @Override
    public Activity updateActivity(Activity activity) {
        if (activity == null || activity.getId() == null) {
            throw new IllegalArgumentException("Atividade ou ID não podem ser nulos");
        }
        
        Optional<Activity> existingActivity = activityRepository.findById(activity.getId());
        if (!existingActivity.isPresent()) {
            throw new IllegalArgumentException("Atividade não encontrada");
        }
        
        return activityRepository.save(activity);
    }
    
    @Override
    public void deleteActivity(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID não pode ser nulo");
        }
        activityRepository.deleteById(id);
    }
}

