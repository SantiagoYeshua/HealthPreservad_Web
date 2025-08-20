package com.healthpreservad.controller;

import com.healthpreservad.model.User;
import com.healthpreservad.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.util.Optional;

/**
 * Controller responsável pela autenticação de usuários.
 * Gerencia login, logout e registro de novos usuários.
 */
@Controller
public class AuthController {
    
    private final UserService userService;
    
    @Autowired
    public AuthController(UserService userService) {
        this.userService = userService;
    }
    
    /**
     * Exibe a página de login/registro.
     */
    @GetMapping("/")
    public String showLoginPage(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }
    
    /**
     * Exibe a página de login/registro.
     */
    @GetMapping("/login")
    public String showLogin(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }
    
    /**
     * Processa o login do usuário.
     */
    @PostMapping("/login")
    public String processLogin(@RequestParam String email, 
                              @RequestParam String password,
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {
        
        Optional<User> userOpt = userService.authenticateUser(email, password);
        
        if (userOpt.isPresent()) {
            session.setAttribute("loggedUser", userOpt.get());
            return "redirect:/dashboard";
        } else {
            redirectAttributes.addFlashAttribute("error", "Email ou senha inválidos");
            return "redirect:/login";
        }
    }
    
    /**
     * Processa o registro de um novo usuário.
     */
    @PostMapping("/register")
    public String processRegister(@Valid @ModelAttribute User user,
                                 BindingResult bindingResult,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        
        if (bindingResult.hasErrors()) {
            model.addAttribute("user", user);
            return "login";
        }
        
        try {
            userService.registerUser(user);
            redirectAttributes.addFlashAttribute("success", "Usuário registrado com sucesso! Faça login.");
            return "redirect:/login";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/login";
        }
    }
    
    /**
     * Processa o logout do usuário.
     */
    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("success", "Logout realizado com sucesso!");
        return "redirect:/login";
    }
}

