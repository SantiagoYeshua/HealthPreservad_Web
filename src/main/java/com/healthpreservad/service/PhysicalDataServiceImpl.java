package com.healthpreservad.service;

import com.healthpreservad.model.PhysicalData;
import com.healthpreservad.model.User;
import com.healthpreservad.repository.PhysicalDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementação do serviço de dados físicos.
 * Segue os princípios SOLID:
 * - SRP: Responsável apenas por operações de dados físicos
 * - OCP: Aberto para extensão através da interface
 * - LSP: Pode ser substituído por qualquer implementação de PhysicalDataService
 * - ISP: Interface específica para operações de dados físicos
 * - DIP: Depende da abstração PhysicalDataRepository, não da implementação
 */
@Service
@Transactional
public class PhysicalDataServiceImpl implements PhysicalDataService {
    
    private final PhysicalDataRepository physicalDataRepository;
    
    @Autowired
    public PhysicalDataServiceImpl(PhysicalDataRepository physicalDataRepository) {
        this.physicalDataRepository = physicalDataRepository;
    }
    
    @Override
    public PhysicalData savePhysicalData(PhysicalData physicalData) {
        if (physicalData == null) {
            throw new IllegalArgumentException("Dados físicos não podem ser nulos");
        }
        
        if (physicalData.getUser() == null) {
            throw new IllegalArgumentException("Usuário é obrigatório para dados físicos");
        }
        
        return physicalDataRepository.save(physicalData);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<PhysicalData> findPhysicalDataById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return physicalDataRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<PhysicalData> findPhysicalDataByUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("Usuário não pode ser nulo");
        }
        return physicalDataRepository.findByUser(user);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<PhysicalData> findPhysicalDataByUserId(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("ID do usuário não pode ser nulo");
        }
        return physicalDataRepository.findByUserId(userId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<PhysicalData> findAllPhysicalData() {
        return physicalDataRepository.findAll();
    }
    
    @Override
    public PhysicalData updatePhysicalData(PhysicalData physicalData) {
        if (physicalData == null || physicalData.getId() == null) {
            throw new IllegalArgumentException("Dados físicos ou ID não podem ser nulos");
        }
        
        Optional<PhysicalData> existingData = physicalDataRepository.findById(physicalData.getId());
        if (!existingData.isPresent()) {
            throw new IllegalArgumentException("Dados físicos não encontrados");
        }
        
        return physicalDataRepository.save(physicalData);
    }
    
    @Override
    public void deletePhysicalData(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID não pode ser nulo");
        }
        physicalDataRepository.deleteById(id);
    }
}

