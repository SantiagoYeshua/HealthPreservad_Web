package com.healthpreservad.service;

import com.healthpreservad.model.PhysicalData;
import com.healthpreservad.model.User;

import java.util.List;
import java.util.Optional;

/**
 * Interface de serviço para operações relacionadas aos dados físicos.
 * Segue o princípio da Responsabilidade Única (SRP) do SOLID.
 */
public interface PhysicalDataService {
    
    /**
     * Salva novos dados físicos para um usuário.
     * @param physicalData os dados físicos a serem salvos
     * @return os dados físicos salvos
     */
    PhysicalData savePhysicalData(PhysicalData physicalData);
    
    /**
     * Busca dados físicos por ID.
     * @param id o ID dos dados físicos
     * @return Optional contendo os dados físicos se encontrados
     */
    Optional<PhysicalData> findPhysicalDataById(Long id);
    
    /**
     * Lista todos os dados físicos de um usuário.
     * @param user o usuário
     * @return lista de dados físicos do usuário
     */
    List<PhysicalData> findPhysicalDataByUser(User user);
    
    /**
     * Lista todos os dados físicos de um usuário por ID.
     * @param userId o ID do usuário
     * @return lista de dados físicos do usuário
     */
    List<PhysicalData> findPhysicalDataByUserId(Long userId);
    
    /**
     * Lista todos os dados físicos.
     * @return lista de todos os dados físicos
     */
    List<PhysicalData> findAllPhysicalData();
    
    /**
     * Atualiza dados físicos existentes.
     * @param physicalData os dados físicos com informações atualizadas
     * @return os dados físicos atualizados
     */
    PhysicalData updatePhysicalData(PhysicalData physicalData);
    
    /**
     * Remove dados físicos do sistema.
     * @param id o ID dos dados físicos a serem removidos
     */
    void deletePhysicalData(Long id);
}

