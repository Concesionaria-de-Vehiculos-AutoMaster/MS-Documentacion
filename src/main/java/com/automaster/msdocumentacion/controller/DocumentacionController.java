package com.automaster.msdocumentacion.controller;

import com.automaster.msdocumentacion.dto.DocumentacionRequestDTO;
import com.automaster.msdocumentacion.dto.DocumentacionResponseDTO;
import com.automaster.msdocumentacion.service.DocumentacionServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/documentacion")
@Tag(name= "Documentacion", description = "Operaciones relacionadas con Documentacion")
public class DocumentacionController {

    @Autowired
    private DocumentacionServiceImpl documentacionService;

    @PostMapping
    @Operation(summary = "Registrar documentación ", description = "Registra la documentación creada")
    public ResponseEntity<DocumentacionResponseDTO> registrarDocumento(@Valid @RequestBody DocumentacionRequestDTO request) {
        log.info("Petición POST recibida para registrar nueva documentación");
        DocumentacionResponseDTO response = documentacionService.registrarDocumentacion(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar documentación por Id", description = "Elimina cualquier documentación por su Id")
    public ResponseEntity<Void> eliminarDocumenatcion(@PathVariable Long id) {
        log.info("Petición DELETE recibida para eliminar documentación ID: {}", id);
        documentacionService.eliminarDocumenatcion(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar documentación por Id", description = "Encuentra documentación por su Id")
    public ResponseEntity<DocumentacionResponseDTO> obtenerPorId(@PathVariable Long id) {
        DocumentacionResponseDTO response = documentacionService.buscarPorId(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}