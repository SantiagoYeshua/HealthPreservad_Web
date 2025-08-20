package com.healthpreservad.service;

import com.healthpreservad.model.FoodIntake;
import com.healthpreservad.model.User;
import com.healthpreservad.repository.FoodIntakeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementação do serviço de alimentação.
 * Segue os princípios SOLID:
 * - SRP: Responsável apenas por operações de alimentação
 * - OCP: Aberto para extensão através da interface
 * - LSP: Pode ser substituído por qualquer implementação de FoodIntakeService
 * - ISP: Interface específica para operações de alimentação
 * - DIP: Depende da abstração FoodIntakeRepository, não da implementação
 */
@Service
@Transactional
public class FoodIntakeServiceImpl implements FoodIntakeService {
    
    private final FoodIntakeRepository foodIntakeRepository;
    
    @Autowired
    public FoodIntakeServiceImpl(FoodIntakeRepository foodIntakeRepository) {
        this.foodIntakeRepository = foodIntakeRepository;
    }
    
    @Override
    public FoodIntake saveFoodIntake(FoodIntake foodIntake) {
        if (foodIntake == null) {
            throw new IllegalArgumentException("Registro de alimentação não pode ser nulo");
        }
        
        if (foodIntake.getUser() == null) {
            throw new IllegalArgumentException("Usuário é obrigatório para registro de alimentação");
        }
        
        return foodIntakeRepository.save(foodIntake);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<FoodIntake> findFoodIntakeById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return foodIntakeRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<FoodIntake> findFoodIntakesByUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("Usuário não pode ser nulo");
        }
        return foodIntakeRepository.findByUser(user);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<FoodIntake> findFoodIntakesByUserId(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("ID do usuário não pode ser nulo");
        }
        return foodIntakeRepository.findByUserId(userId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<FoodIntake> findAllFoodIntakes() {
        return foodIntakeRepository.findAll();
    }
    
    @Override
    public FoodIntake updateFoodIntake(FoodIntake foodIntake) {
        if (foodIntake == null || foodIntake.getId() == null) {
            throw new IllegalArgumentException("Registro de alimentação ou ID não podem ser nulos");
        }
        
        Optional<FoodIntake> existingFoodIntake = foodIntakeRepository.findById(foodIntake.getId());
        if (!existingFoodIntake.isPresent()) {
            throw new IllegalArgumentException("Registro de alimentação não encontrado");
        }
        
        return foodIntakeRepository.save(foodIntake);
    }
    
    @Override
    public void deleteFoodIntake(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID não pode ser nulo");
        }
        foodIntakeRepository.deleteById(id);
    }
}

