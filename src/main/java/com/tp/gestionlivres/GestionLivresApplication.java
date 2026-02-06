package com.tp.gestionlivres;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application Spring Boot.
 * Point d'entrée de l'application de gestion de livres.
 */
@SpringBootApplication
public class GestionLivresApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(GestionLivresApplication.class, args);
        
        System.out.println("\n========================================");
        System.out.println("Application démarrée avec succès !");
        System.out.println("========================================");
        System.out.println("Interface Web : http://localhost:8080");
        System.out.println("API REST (Swagger) : http://localhost:8080/swagger-ui.html");
        System.out.println("Console H2 : http://localhost:8080/h2-console");
        System.out.println("  - JDBC URL: jdbc:h2:mem:livresdb");
        System.out.println("  - Username: sa");
        System.out.println("  - Password: (vide)");
        System.out.println("========================================\n");
    }
}
