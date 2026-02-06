package com.tp.gestionlivres.service;

import com.tp.gestionlivres.entity.Livre;
import com.tp.gestionlivres.repository.LivreRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Tests unitaires du service LivreService.
 */
@ExtendWith(MockitoExtension.class)
class LivreServiceTest {
    
    @Mock
    private LivreRepository livreRepository;
    
    @InjectMocks
    private LivreService livreService;
    
    private Livre livre1;
    private Livre livre2;
    
    @BeforeEach
    void setUp() {
        livre1 = new Livre("Clean Code", "Robert C. Martin", 42.50);
        livre1.setId(1L);
        
        livre2 = new Livre("Effective Java", "Joshua Bloch", 48.99);
        livre2.setId(2L);
    }
    
    @Test
    void testGetAllLivres() {
        // Arrange
        List<Livre> livres = Arrays.asList(livre1, livre2);
        when(livreRepository.findAll()).thenReturn(livres);
        
        // Act
        List<Livre> result = livreService.getAllLivres();
        
        // Assert
        assertEquals(2, result.size());
        verify(livreRepository, times(1)).findAll();
    }
    
    @Test
    void testGetLivreById() {
        // Arrange
        when(livreRepository.findById(1L)).thenReturn(Optional.of(livre1));
        
        // Act
        Optional<Livre> result = livreService.getLivreById(1L);
        
        // Assert
        assertTrue(result.isPresent());
        assertEquals("Clean Code", result.get().getTitre());
        verify(livreRepository, times(1)).findById(1L);
    }
    
    @Test
    void testCreateLivre() {
        // Arrange
        when(livreRepository.save(any(Livre.class))).thenReturn(livre1);
        
        // Act
        Livre result = livreService.createLivre(livre1);
        
        // Assert
        assertNotNull(result);
        assertEquals("Clean Code", result.getTitre());
        verify(livreRepository, times(1)).save(any(Livre.class));
    }
    
    @Test
    void testUpdateLivre() {
        // Arrange
        Livre updatedLivre = new Livre("Clean Code Updated", "Robert C. Martin", 50.00);
        when(livreRepository.findById(1L)).thenReturn(Optional.of(livre1));
        when(livreRepository.save(any(Livre.class))).thenReturn(updatedLivre);
        
        // Act
        Livre result = livreService.updateLivre(1L, updatedLivre);
        
        // Assert
        assertNotNull(result);
        assertEquals("Clean Code Updated", result.getTitre());
        verify(livreRepository, times(1)).findById(1L);
        verify(livreRepository, times(1)).save(any(Livre.class));
    }
    
    @Test
    void testDeleteLivre() {
        // Arrange
        when(livreRepository.findById(1L)).thenReturn(Optional.of(livre1));
        doNothing().when(livreRepository).delete(any(Livre.class));
        
        // Act
        livreService.deleteLivre(1L);
        
        // Assert
        verify(livreRepository, times(1)).findById(1L);
        verify(livreRepository, times(1)).delete(any(Livre.class));
    }
    
    @Test
    void testDeleteLivreNotFound() {
        // Arrange
        when(livreRepository.findById(999L)).thenReturn(Optional.empty());
        
        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            livreService.deleteLivre(999L);
        });
    }
}
