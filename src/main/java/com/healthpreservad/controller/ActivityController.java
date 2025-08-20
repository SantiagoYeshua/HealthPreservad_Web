package com.healthpreservad.controller;

import com.healthpreservad.model.Activity;
import com.healthpreservad.model.User;
import com.healthpreservad.service.ActivityService;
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
 * Controller responsável pelo gerenciamento de atividades.
 * Implementa operações CRUD para atividades do usuário logado.
 */
@Controller
@RequestMapping("/activities")
public class ActivityController {
    
    private final ActivityService activityService;
    
    @Autowired
    public ActivityController(ActivityService activityService) {
        this.activityService = activityService;
    }
    
    /**
     * Lista todas as atividades do usuário logado.
     */
    @GetMapping
    public String listActivities(HttpSession session, Model model) {
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null) {
            return "redirect:/login";
        }
        
        List<Activity> activities = activityService.findActivitiesByUserId(loggedUser.getId());
        model.addAttribute("activities", activities);
        model.addAttribute("activity", new Activity());
        
        return "activities";
    }
    
    /**
     * Adiciona uma nova atividade.
     */
    @PostMapping("/add")
    public String addActivity(@Valid @ModelAttribute Activity activity,
                             BindingResult bindingResult,
                             HttpSession session,
                             RedirectAttributes redirectAttributes,
                             Model model) {
        
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null) {
            return "redirect:/login";
        }
        
        if (bindingResult.hasErrors()) {
            List<Activity> activities = activityService.findActivitiesByUserId(loggedUser.getId());
            model.addAttribute("activities", activities);
            return "activities";
        }
        
        try {
            activity.setUser(loggedUser);
            activityService.saveActivity(activity);
            redirectAttributes.addFlashAttribute("success", "Atividade adicionada com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erro ao adicionar atividade: " + e.getMessage());
        }
        
        return "redirect:/activities";
    }
    
    /**
     * Exclui uma atividade.
     */
    @PostMapping("/delete/{id}")
    public String deleteActivity(@PathVariable Long id,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null) {
            return "redirect:/login";
        }
        
        try {
            Optional<Activity> activityOpt = activityService.findActivityById(id);
            
            if (activityOpt.isPresent() && 
                activityOpt.get().getUser().getId().equals(loggedUser.getId())) {
                activityService.deleteActivity(id);
                redirectAttributes.addFlashAttribute("success", "Atividade excluída com sucesso!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Atividade não encontrada ou não pertence ao usuário.");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erro ao excluir atividade: " + e.getMessage());
        }
        
        return "redirect:/activities";
    }
    
    /**
     * Atualiza uma atividade existente.
     */
    @PostMapping("/update/{id}")
    public String updateActivity(@PathVariable Long id,
                               @Valid @ModelAttribute Activity activity,
                               BindingResult bindingResult,
                               HttpSession session,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null) {
            return "redirect:/login";
        }
        
        if (bindingResult.hasErrors()) {
            List<Activity> activities = activityService.findActivitiesByUserId(loggedUser.getId());
            model.addAttribute("activities", activities);
            return "activities";
        }
        
        try {
            Optional<Activity> existingActivityOpt = activityService.findActivityById(id);
            
            if (existingActivityOpt.isPresent() && 
                existingActivityOpt.get().getUser().getId().equals(loggedUser.getId())) {
                
                activity.setId(id);
                activity.setUser(loggedUser);
                activityService.updateActivity(activity);
                redirectAttributes.addFlashAttribute("success", "Atividade atualizada com sucesso!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Atividade não encontrada ou não pertence ao usuário.");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erro ao atualizar atividade: " + e.getMessage());
        }
        
        return "redirect:/activities";
    }
}

