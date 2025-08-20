package com.healthpreservad.controller;

import com.healthpreservad.model.PhysicalData;
import com.healthpreservad.model.User;
import com.healthpreservad.service.PhysicalDataService;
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
 * Controller responsável pelo gerenciamento de dados físicos.
 * Implementa operações CRUD para dados físicos do usuário logado.
 */
@Controller
@RequestMapping("/physical-data")
public class PhysicalDataController {
    
    private final PhysicalDataService physicalDataService;
    
    @Autowired
    public PhysicalDataController(PhysicalDataService physicalDataService) {
        this.physicalDataService = physicalDataService;
    }
    
    /**
     * Lista todos os dados físicos do usuário logado.
     */
    @GetMapping
    public String listPhysicalData(HttpSession session, Model model) {
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null) {
            return "redirect:/login";
        }
        
        List<PhysicalData> physicalDataList = physicalDataService.findPhysicalDataByUserId(loggedUser.getId());
        model.addAttribute("physicalDataList", physicalDataList);
        model.addAttribute("physicalData", new PhysicalData());
        
        return "physical-data";
    }
    
    /**
     * Adiciona novos dados físicos.
     */
    @PostMapping("/add")
    public String addPhysicalData(@Valid @ModelAttribute PhysicalData physicalData,
                                 BindingResult bindingResult,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null) {
            return "redirect:/login";
        }
        
        if (bindingResult.hasErrors()) {
            List<PhysicalData> physicalDataList = physicalDataService.findPhysicalDataByUserId(loggedUser.getId());
            model.addAttribute("physicalDataList", physicalDataList);
            return "physical-data";
        }
        
        try {
            physicalData.setUser(loggedUser);
            physicalDataService.savePhysicalData(physicalData);
            redirectAttributes.addFlashAttribute("success", "Dados físicos adicionados com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erro ao adicionar dados físicos: " + e.getMessage());
        }
        
        return "redirect:/physical-data";
    }
    
    /**
     * Exclui dados físicos.
     */
    @PostMapping("/delete/{id}")
    public String deletePhysicalData(@PathVariable Long id,
                                   HttpSession session,
                                   RedirectAttributes redirectAttributes) {
        
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null) {
            return "redirect:/login";
        }
        
        try {
            Optional<PhysicalData> physicalDataOpt = physicalDataService.findPhysicalDataById(id);
            
            if (physicalDataOpt.isPresent() && 
                physicalDataOpt.get().getUser().getId().equals(loggedUser.getId())) {
                physicalDataService.deletePhysicalData(id);
                redirectAttributes.addFlashAttribute("success", "Dados físicos excluídos com sucesso!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Dados físicos não encontrados ou não pertencem ao usuário.");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erro ao excluir dados físicos: " + e.getMessage());
        }
        
        return "redirect:/physical-data";
    }
    
    /**
     * Atualiza dados físicos existentes.
     */
    @PostMapping("/update/{id}")
    public String updatePhysicalData(@PathVariable Long id,
                                   @Valid @ModelAttribute PhysicalData physicalData,
                                   BindingResult bindingResult,
                                   HttpSession session,
                                   RedirectAttributes redirectAttributes,
                                   Model model) {
        
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null) {
            return "redirect:/login";
        }
        
        if (bindingResult.hasErrors()) {
            List<PhysicalData> physicalDataList = physicalDataService.findPhysicalDataByUserId(loggedUser.getId());
            model.addAttribute("physicalDataList", physicalDataList);
            return "physical-data";
        }
        
        try {
            Optional<PhysicalData> existingDataOpt = physicalDataService.findPhysicalDataById(id);
            
            if (existingDataOpt.isPresent() && 
                existingDataOpt.get().getUser().getId().equals(loggedUser.getId())) {
                
                physicalData.setId(id);
                physicalData.setUser(loggedUser);
                physicalDataService.updatePhysicalData(physicalData);
                redirectAttributes.addFlashAttribute("success", "Dados físicos atualizados com sucesso!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Dados físicos não encontrados ou não pertencem ao usuário.");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erro ao atualizar dados físicos: " + e.getMessage());
        }
        
        return "redirect:/physical-data";
    }
}

