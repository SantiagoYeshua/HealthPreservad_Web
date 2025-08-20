package com.healthpreservad.service;

import com.healthpreservad.model.User;
import com.healthpreservad.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementação do serviço de usuário.
 * Segue os princípios SOLID:
 * - SRP: Responsável apenas por operações de usuário
 * - OCP: Aberto para extensão através da interface
 * - LSP: Pode ser substituído por qualquer implementação de UserService
 * - ISP: Interface específica para operações de usuário
 * - DIP: Depende da abstração UserRepository, não da implementação
 */
@Service
@Transactional
public class UserServiceImpl implements UserService {
    
    private final UserRepository userRepository;
    
    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    @Override
    public User registerUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("Usuário não pode ser nulo");
        }
        
        if (isEmailInUse(user.getEmail())) {
            throw new IllegalArgumentException("Email já está em uso");
        }
        
        // Em um sistema real, a senha deveria ser criptografada aqui
        // user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        return userRepository.save(user);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<User> authenticateUser(String email, String password) {
        if (email == null || password == null) {
            return Optional.empty();
        }
        
        Optional<User> userOpt = userRepository.findByEmail(email);
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // Em um sistema real, deveria comparar com senha criptografada
            // if (passwordEncoder.matches(password, user.getPassword())) {
            if (password.equals(user.getPassword())) {
                return Optional.of(user);
            }
        }
        
        return Optional.empty();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<User> findUserById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return userRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<User> findUserByEmail(String email) {
        if (email == null) {
            return Optional.empty();
        }
        return userRepository.findByEmail(email);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }
    
    @Override
    public User updateUser(User user) {
        if (user == null || user.getId() == null) {
            throw new IllegalArgumentException("Usuário ou ID não pode ser nulo");
        }
        
        Optional<User> existingUser = userRepository.findById(user.getId());
        if (!existingUser.isPresent()) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }
        
        return userRepository.save(user);
    }
    
    @Override
    public void deleteUser(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID não pode ser nulo");
        }
        userRepository.deleteById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean isEmailInUse(String email) {
        if (email == null) {
            return false;
        }
        return userRepository.existsByEmail(email);
    }
}

