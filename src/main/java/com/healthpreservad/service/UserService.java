package com.healthpreservad.service;

import com.healthpreservad.model.User;

import java.util.List;
import java.util.Optional;

/**
 * Interface de serviço para operações relacionadas ao usuário.
 * Segue o princípio da Responsabilidade Única (SRP) do SOLID.
 */
public interface UserService {
    
    /**
     * Registra um novo usuário no sistema.
     * @param user o usuário a ser registrado
     * @return o usuário registrado
     * @throws IllegalArgumentException se o email já estiver em uso
     */
    User registerUser(User user);
    
    /**
     * Autentica um usuário com email e senha.
     * @param email o email do usuário
     * @param password a senha do usuário
     * @return Optional contendo o usuário se a autenticação for bem-sucedida
     */
    Optional<User> authenticateUser(String email, String password);
    
    /**
     * Busca um usuário por ID.
     * @param id o ID do usuário
     * @return Optional contendo o usuário se encontrado
     */
    Optional<User> findUserById(Long id);
    
    /**
     * Busca um usuário por email.
     * @param email o email do usuário
     * @return Optional contendo o usuário se encontrado
     */
    Optional<User> findUserByEmail(String email);
    
    /**
     * Lista todos os usuários.
     * @return lista de todos os usuários
     */
    List<User> findAllUsers();
    
    /**
     * Atualiza os dados de um usuário.
     * @param user o usuário com dados atualizados
     * @return o usuário atualizado
     */
    User updateUser(User user);
    
    /**
     * Remove um usuário do sistema.
     * @param id o ID do usuário a ser removido
     */
    void deleteUser(Long id);
    
    /**
     * Verifica se um email já está em uso.
     * @param email o email a ser verificado
     * @return true se o email já estiver em uso
     */
    boolean isEmailInUse(String email);
}

