package com.tp.gestionlivres.config;

import com.tp.gestionlivres.entity.Livre;
import com.tp.gestionlivres.repository.LivreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration pour initialiser la base de données avec des données de démonstration.
 */
@Configuration
public class DataInitializer {
    
    @Bean
    CommandLineRunner initDatabase(LivreRepository repository) {
        return args -> {
            // Vérifier si la base est vide
            if (repository.count() == 0) {
                System.out.println("Initialisation de la base de données avec des données de démonstration...");
                
                repository.save(new Livre("Le Parachutage", "Norbert Zongo", 5000.0));
                repository.save(new Livre("Crépuscule des temps anciens", "Nazi Boni", 4500.0));
                repository.save(new Livre("La Révolte de Tao", "Titinga Pacere", 6000.0));
                repository.save(new Livre("Le Regard du Roi", "Camara Laye", 5500.0));
                repository.save(new Livre("Le Fabuleux Voyage de Kemisara", "Bernadette Sanou", 4000.0));
                
                System.out.println("✓ " + repository.count() + " livres ajoutés avec succès !");
            }
        };
    }
}
