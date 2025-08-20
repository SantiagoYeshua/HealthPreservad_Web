package com.healthpreservad.controller;

import com.healthpreservad.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import javax.servlet.http.HttpSession;

/**
 * Controller responsável pelo dashboard principal.
 * Exibe o menu de navegação para as diferentes funcionalidades.
 */
@Controller
public class DashboardController {
    
    /**
     * Exibe o dashboard principal com as opções de navegação.
     */
    @GetMapping("/dashboard")
    public String showDashboard(HttpSession session, Model model) {
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null) {
            return "redirect:/login";
        }
        
        model.addAttribute("user", loggedUser);
        return "dashboard";
    }
}

