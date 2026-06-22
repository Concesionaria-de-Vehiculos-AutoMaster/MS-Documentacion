package com.automaster.msdocumentacion;

import com.automaster.msdocumentacion.dto.DocumentacionRequestDTO;
import com.automaster.msdocumentacion.model.Documentacion;
import com.automaster.msdocumentacion.repository.DocumentacionRepository;
import com.automaster.msdocumentacion.service.DocumentacionServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DocumentacionServiceTest {

    @Mock
    private DocumentacionRepository documentacionRepository;

    @InjectMocks
    private DocumentacionServiceImpl documentacionService;

    private Documentacion documentacion;

    @BeforeEach
    void setUp() {
        documentacion = new Documentacion();
        documentacion.setId(1L);
        documentacion.setIdCliente(10L);
        documentacion.setIdVehiculo(5L);
        documentacion.setPatente("ABCD12");
        documentacion.setEstadoPatente("AL DIA");
        documentacion.setImpuestoPagado(true);
        documentacion.setMontoImpuesto(120000.0);
        documentacion.setFechaVencimientoImpuesto(LocalDateTime.now());
    }

    @Test
    void testListarTodos() {
        // Arrange
        when(documentacionRepository.findAll()).thenReturn(List.of(documentacion));

        // Act
        List<DocumentacionRequestDTO> resultado = documentacionService.listarTodos();

        // Assert
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(documentacionRepository, times(1)).findAll();
    }

    @Test
    void testBuscarPorIdExitoso() {
        // Arrange
        when(documentacionRepository.findById(1L)).thenReturn(Optional.of(documentacion));

        // Act
        Documentacion resultado = documentacionService.buscarPorId(1L);

        // Assert
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        verify(documentacionRepository, times(1)).findById(1L);
    }

    @Test
    void testBuscarPorIdNoEncontrado() {
        // Arrange
        when(documentacionRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResponseStatusException.class, () -> documentacionService.buscarPorId(1L));
        verify(documentacionRepository, times(1)).findById(1L);
    }

    @Test
    void testGuardarDocumentacion() {
        // Arrange
        when(documentacionRepository.save(any(Documentacion.class))).thenReturn(documentacion);

        // Act
        Documentacion resultado = documentacionService.registrarDocumentacion(documentacion);

        assertNotNull(resultado);
        assertEquals("ABCD12", resultado.getPatente());
        verify(documentacionRepository, times(1)).save(any(Documentacion.class));
    }

    @Test
    void testEliminarDocumentacionExitoso() {
        // Arrange
        when(documentacionRepository.findById(1L)).thenReturn(Optional.of(documentacion));
        doNothing().when(documentacionRepository).deleteById(1L);

        // Act & Assert
        // NOTA: Si en tu servicio se llama simplemente 'eliminar', cámbialo aquí
        assertDoesNotThrow(() -> documentacionService.eliminarDocumenatcion(1L));
        verify(documentacionRepository, times(1)).findById(1L);
        verify(documentacionRepository, times(1)).deleteById(1L);
    }

    @Test
    void testEliminarDocumentacionNoEncontrado() {
        // Arrange
        when(documentacionRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResponseStatusException.class, () -> documentacionService.eliminarDocumenatcion(1L));
        verify(documentacionRepository, times(1)).findById(1L);
        verify(documentacionRepository, never()).deleteById(anyLong());
    }
}