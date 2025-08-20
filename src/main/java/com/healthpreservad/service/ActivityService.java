package com.healthpreservad.service;

import com.healthpreservad.model.Activity;
import com.healthpreservad.model.User;

import java.util.List;
import java.util.Optional;

/**
 * Interface de serviço para operações relacionadas às atividades.
 * Segue o princípio da Responsabilidade Única (SRP) do SOLID.
 */
public interface ActivityService {
    
    /**
     * Salva uma nova atividade para um usuário.
     * @param activity a atividade a ser salva
     * @return a atividade salva
     */
    Activity saveActivity(Activity activity);
    
    /**
     * Busca uma atividade por ID.
     * @param id o ID da atividade
     * @return Optional contendo a atividade se encontrada
     */
    Optional<Activity> findActivityById(Long id);
    
    /**
     * Lista todas as atividades de um usuário.
     * @param user o usuário
     * @return lista de atividades do usuário
     */
    List<Activity> findActivitiesByUser(User user);
    
    /**
     * Lista todas as atividades de um usuário por ID.
     * @param userId o ID do usuário
     * @return lista de atividades do usuário
     */
    List<Activity> findActivitiesByUserId(Long userId);
    
    /**
     * Lista todas as atividades.
     * @return lista de todas as atividades
     */
    List<Activity> findAllActivities();
    
    /**
     * Atualiza uma atividade existente.
     * @param activity a atividade com informações atualizadas
     * @return a atividade atualizada
     */
    Activity updateActivity(Activity activity);
    
    /**
     * Remove uma atividade do sistema.
     * @param id o ID da atividade a ser removida
     */
    void deleteActivity(Long id);
}

