package com.tp.gestionlivres.service;

import com.tp.gestionlivres.entity.Livre;
import com.tp.gestionlivres.repository.LivreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service métier pour la gestion des livres.
 * Contient la logique métier de l'application.
 */
@Service
@Transactional
public class LivreService {
    
    private final LivreRepository livreRepository;
    
    @Autowired
    public LivreService(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }
    
    /**
     * Récupère tous les livres
     */
    public List<Livre> getAllLivres() {
        return livreRepository.findAll();
    }
    
    /**
     * Récupère un livre par son identifiant
     */
    public Optional<Livre> getLivreById(Long id) {
        return livreRepository.findById(id);
    }
    
    /**
     * Crée un nouveau livre
     */
    public Livre createLivre(Livre livre) {
        return livreRepository.save(livre);
    }
    
    /**
     * Met à jour un livre existant
     */
    public Livre updateLivre(Long id, Livre livreDetails) {
        Livre livre = livreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livre non trouvé avec l'id : " + id));
        
        livre.setTitre(livreDetails.getTitre());
        livre.setAuteur(livreDetails.getAuteur());
        livre.setPrix(livreDetails.getPrix());
        
        return livreRepository.save(livre);
    }
    
    /**
     * Supprime un livre
     */
    public void deleteLivre(Long id) {
        Livre livre = livreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livre non trouvé avec l'id : " + id));
        livreRepository.delete(livre);
    }
    
    /**
     * Recherche des livres par auteur
     */
    public List<Livre> findByAuteur(String auteur) {
        return livreRepository.findByAuteur(auteur);
    }
    
    /**
     * Recherche des livres par titre (recherche partielle)
     */
    public List<Livre> findByTitre(String titre) {
        return livreRepository.findByTitreContainingIgnoreCase(titre);
    }
}
