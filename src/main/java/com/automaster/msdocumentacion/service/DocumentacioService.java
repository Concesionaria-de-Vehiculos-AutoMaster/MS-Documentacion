package com.automaster.msdocumentacion.service;

import com.automaster.msdocumentacion.dto.DocumentacionResponseDTO;

import java.util.List;

public interface DocumentacioService {
    void eliminarDocumenatcion(Long id);
    List<DocumentacionResponseDTO> listarTodos();
}
