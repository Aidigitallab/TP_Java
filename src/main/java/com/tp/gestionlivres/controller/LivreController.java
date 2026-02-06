package com.tp.gestionlivres.controller;

import com.tp.gestionlivres.entity.Livre;
import com.tp.gestionlivres.service.LivreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

/**
 * Contrôleur MVC pour l'interface web Thymeleaf.
 * Gère les pages HTML et les interactions utilisateur.
 */
@Controller
@RequestMapping("/")
public class LivreController {
    
    private final LivreService livreService;
    
    @Autowired
    public LivreController(LivreService livreService) {
        this.livreService = livreService;
    }
    
    /**
     * Page d'accueil - Liste de tous les livres
     */
    @GetMapping
    public String index(Model model) {
        model.addAttribute("livres", livreService.getAllLivres());
        return "index";
    }
    
    /**
     * Affiche le formulaire d'ajout d'un nouveau livre
     */
    @GetMapping("/livres/nouveau")
    public String showCreateForm(Model model) {
        model.addAttribute("livre", new Livre());
        return "livre-form";
    }
    
    /**
     * Traite la soumission du formulaire de création
     */
    @PostMapping("/livres")
    public String createLivre(@Valid @ModelAttribute("livre") Livre livre, 
                              BindingResult result, 
                              Model model) {
        if (result.hasErrors()) {
            return "livre-form";
        }
        livreService.createLivre(livre);
        return "redirect:/";
    }
    
    /**
     * Affiche le formulaire d'édition d'un livre
     */
    @GetMapping("/livres/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Livre livre = livreService.getLivreById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID de livre invalide : " + id));
        model.addAttribute("livre", livre);
        return "livre-form";
    }
    
    /**
     * Traite la mise à jour d'un livre
     */
    @PostMapping("/livres/update/{id}")
    public String updateLivre(@PathVariable("id") Long id, 
                              @Valid @ModelAttribute("livre") Livre livre,
                              BindingResult result, 
                              Model model) {
        if (result.hasErrors()) {
            livre.setId(id);
            return "livre-form";
        }
        livreService.updateLivre(id, livre);
        return "redirect:/";
    }
    
    /**
     * Supprime un livre
     */
    @GetMapping("/livres/delete/{id}")
    public String deleteLivre(@PathVariable("id") Long id) {
        livreService.deleteLivre(id);
        return "redirect:/";
    }
}
