package com.automaster.msdocumentacion.controller;

import com.automaster.msdocumentacion.dto.DocumentacionRequestDTO;
import com.automaster.msdocumentacion.dto.DocumentacionResponseDTO;
import com.automaster.msdocumentacion.service.DocumentacionServiceImpl;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/documentacion")
public class DocumentacionController {

    @Autowired
    private DocumentacionServiceImpl documentacionService;

    @PostMapping
    public ResponseEntity<DocumentacionResponseDTO> registrarDocumento(@Valid @RequestBody DocumentacionRequestDTO request) {
        log.info("Petición POST recibida para registrar nueva documentación");
        DocumentacionResponseDTO response = documentacionService.registrarDocumentacion(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}