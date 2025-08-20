package com.healthpreservad.service;

import com.healthpreservad.model.FoodIntake;
import com.healthpreservad.model.User;

import java.util.List;
import java.util.Optional;

/**
 * Interface de serviço para operações relacionadas à alimentação.
 * Segue o princípio da Responsabilidade Única (SRP) do SOLID.
 */
public interface FoodIntakeService {
    
    /**
     * Salva um novo registro de alimentação para um usuário.
     * @param foodIntake o registro de alimentação a ser salvo
     * @return o registro de alimentação salvo
     */
    FoodIntake saveFoodIntake(FoodIntake foodIntake);
    
    /**
     * Busca um registro de alimentação por ID.
     * @param id o ID do registro de alimentação
     * @return Optional contendo o registro se encontrado
     */
    Optional<FoodIntake> findFoodIntakeById(Long id);
    
    /**
     * Lista todos os registros de alimentação de um usuário.
     * @param user o usuário
     * @return lista de registros de alimentação do usuário
     */
    List<FoodIntake> findFoodIntakesByUser(User user);
    
    /**
     * Lista todos os registros de alimentação de um usuário por ID.
     * @param userId o ID do usuário
     * @return lista de registros de alimentação do usuário
     */
    List<FoodIntake> findFoodIntakesByUserId(Long userId);
    
    /**
     * Lista todos os registros de alimentação.
     * @return lista de todos os registros de alimentação
     */
    List<FoodIntake> findAllFoodIntakes();
    
    /**
     * Atualiza um registro de alimentação existente.
     * @param foodIntake o registro com informações atualizadas
     * @return o registro atualizado
     */
    FoodIntake updateFoodIntake(FoodIntake foodIntake);
    
    /**
     * Remove um registro de alimentação do sistema.
     * @param id o ID do registro a ser removido
     */
    void deleteFoodIntake(Long id);
}

