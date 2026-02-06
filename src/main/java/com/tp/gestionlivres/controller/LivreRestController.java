package com.tp.gestionlivres.controller;

import com.tp.gestionlivres.entity.Livre;
import com.tp.gestionlivres.service.LivreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * Contrôleur REST pour l'API de gestion des livres.
 * Expose les endpoints REST conformes aux principes REST.
 */
@RestController
@RequestMapping("/api/livres")
@Tag(name = "Livres", description = "API de gestion des livres")
public class LivreRestController {
    
    private final LivreService livreService;
    
    @Autowired
    public LivreRestController(LivreService livreService) {
        this.livreService = livreService;
    }
    
    /**
     * GET - Récupère tous les livres
     */
    @GetMapping
    @Operation(summary = "Récupérer tous les livres", 
               description = "Retourne la liste complète de tous les livres")
    @ApiResponse(responseCode = "200", description = "Liste des livres récupérée avec succès")
    public ResponseEntity<List<Livre>> getAllLivres() {
        List<Livre> livres = livreService.getAllLivres();
        return ResponseEntity.ok(livres);
    }
    
    /**
     * GET - Récupère un livre par son ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un livre par ID", 
               description = "Retourne un livre spécifique basé sur son identifiant")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Livre trouvé"),
        @ApiResponse(responseCode = "404", description = "Livre non trouvé")
    })
    public ResponseEntity<Livre> getLivreById(
            @Parameter(description = "ID du livre à récupérer") 
            @PathVariable Long id) {
        return livreService.getLivreById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * POST - Crée un nouveau livre
     */
    @PostMapping
    @Operation(summary = "Créer un nouveau livre", 
               description = "Ajoute un nouveau livre à la base de données")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Livre créé avec succès"),
        @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    public ResponseEntity<Livre> createLivre(
            @Parameter(description = "Livre à créer") 
            @Valid @RequestBody Livre livre) {
        Livre nouveauLivre = livreService.createLivre(livre);
        return ResponseEntity.status(HttpStatus.CREATED).body(nouveauLivre);
    }
    
    /**
     * PUT - Met à jour un livre existant
     */
    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un livre", 
               description = "Met à jour les informations d'un livre existant")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Livre mis à jour avec succès"),
        @ApiResponse(responseCode = "404", description = "Livre non trouvé"),
        @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    public ResponseEntity<Livre> updateLivre(
            @Parameter(description = "ID du livre à mettre à jour") 
            @PathVariable Long id,
            @Parameter(description = "Nouvelles informations du livre") 
            @Valid @RequestBody Livre livre) {
        try {
            Livre livreUpdated = livreService.updateLivre(id, livre);
            return ResponseEntity.ok(livreUpdated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * DELETE - Supprime un livre
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un livre", 
               description = "Supprime un livre de la base de données")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Livre supprimé avec succès"),
        @ApiResponse(responseCode = "404", description = "Livre non trouvé")
    })
    public ResponseEntity<Void> deleteLivre(
            @Parameter(description = "ID du livre à supprimer") 
            @PathVariable Long id) {
        try {
            livreService.deleteLivre(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * GET - Recherche des livres par auteur
     */
    @GetMapping("/auteur/{auteur}")
    @Operation(summary = "Rechercher par auteur", 
               description = "Retourne tous les livres d'un auteur spécifique")
    public ResponseEntity<List<Livre>> findByAuteur(
            @Parameter(description = "Nom de l'auteur") 
            @PathVariable String auteur) {
        List<Livre> livres = livreService.findByAuteur(auteur);
        return ResponseEntity.ok(livres);
    }
}
