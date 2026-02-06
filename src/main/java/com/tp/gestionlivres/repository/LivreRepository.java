package com.tp.gestionlivres.repository;

import com.tp.gestionlivres.entity.Livre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour la gestion de la persistance des livres.
 * Spring Data JPA génère automatiquement l'implémentation des méthodes CRUD.
 */
@Repository
public interface LivreRepository extends JpaRepository<Livre, Long> {
    
    // Méthodes de recherche personnalisées (optionnelles)
    List<Livre> findByAuteur(String auteur);
    
    List<Livre> findByTitreContainingIgnoreCase(String titre);
    
    List<Livre> findByPrixLessThanEqual(Double prix);
}
