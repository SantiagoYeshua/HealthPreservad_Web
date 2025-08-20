package com.healthpreservad.controller;

import com.healthpreservad.model.FoodIntake;
import com.healthpreservad.model.User;
import com.healthpreservad.service.FoodIntakeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

/**
 * Controller responsável pelo gerenciamento de alimentação.
 * Implementa operações CRUD para registros de alimentação do usuário logado.
 */
@Controller
@RequestMapping("/food-intake")
public class FoodIntakeController {
    
    private final FoodIntakeService foodIntakeService;
    
    @Autowired
    public FoodIntakeController(FoodIntakeService foodIntakeService) {
        this.foodIntakeService = foodIntakeService;
    }
    
    /**
     * Lista todos os registros de alimentação do usuário logado.
     */
    @GetMapping
    public String listFoodIntakes(HttpSession session, Model model) {
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null) {
            return "redirect:/login";
        }
        
        List<FoodIntake> foodIntakes = foodIntakeService.findFoodIntakesByUserId(loggedUser.getId());
        model.addAttribute("foodIntakes", foodIntakes);
        model.addAttribute("foodIntake", new FoodIntake());
        
        return "food-intake";
    }
    
    /**
     * Adiciona um novo registro de alimentação.
     */
    @PostMapping("/add")
    public String addFoodIntake(@Valid @ModelAttribute FoodIntake foodIntake,
                               BindingResult bindingResult,
                               HttpSession session,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null) {
            return "redirect:/login";
        }
        
        if (bindingResult.hasErrors()) {
            List<FoodIntake> foodIntakes = foodIntakeService.findFoodIntakesByUserId(loggedUser.getId());
            model.addAttribute("foodIntakes", foodIntakes);
            return "food-intake";
        }
        
        try {
            foodIntake.setUser(loggedUser);
            foodIntakeService.saveFoodIntake(foodIntake);
            redirectAttributes.addFlashAttribute("success", "Registro de alimentação adicionado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erro ao adicionar registro de alimentação: " + e.getMessage());
        }
        
        return "redirect:/food-intake";
    }
    
    /**
     * Exclui um registro de alimentação.
     */
    @PostMapping("/delete/{id}")
    public String deleteFoodIntake(@PathVariable Long id,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null) {
            return "redirect:/login";
        }
        
        try {
            Optional<FoodIntake> foodIntakeOpt = foodIntakeService.findFoodIntakeById(id);
            
            if (foodIntakeOpt.isPresent() && 
                foodIntakeOpt.get().getUser().getId().equals(loggedUser.getId())) {
                foodIntakeService.deleteFoodIntake(id);
                redirectAttributes.addFlashAttribute("success", "Registro de alimentação excluído com sucesso!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Registro de alimentação não encontrado ou não pertence ao usuário.");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erro ao excluir registro de alimentação: " + e.getMessage());
        }
        
        return "redirect:/food-intake";
    }
    
    /**
     * Atualiza um registro de alimentação existente.
     */
    @PostMapping("/update/{id}")
    public String updateFoodIntake(@PathVariable Long id,
                                 @Valid @ModelAttribute FoodIntake foodIntake,
                                 BindingResult bindingResult,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null) {
            return "redirect:/login";
        }
        
        if (bindingResult.hasErrors()) {
            List<FoodIntake> foodIntakes = foodIntakeService.findFoodIntakesByUserId(loggedUser.getId());
            model.addAttribute("foodIntakes", foodIntakes);
            return "food-intake";
        }
        
        try {
            Optional<FoodIntake> existingFoodIntakeOpt = foodIntakeService.findFoodIntakeById(id);
            
            if (existingFoodIntakeOpt.isPresent() && 
                existingFoodIntakeOpt.get().getUser().getId().equals(loggedUser.getId())) {
                
                foodIntake.setId(id);
                foodIntake.setUser(loggedUser);
                foodIntakeService.updateFoodIntake(foodIntake);
                redirectAttributes.addFlashAttribute("success", "Registro de alimentação atualizado com sucesso!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Registro de alimentação não encontrado ou não pertence ao usuário.");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erro ao atualizar registro de alimentação: " + e.getMessage());
        }
        
        return "redirect:/food-intake";
    }
}

