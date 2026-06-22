package com.automaster.msdocumentacion.controller;

import com.automaster.msdocumentacion.assemblers.DocumentacionModelAssembler;
import com.automaster.msdocumentacion.dto.DocumentacionResponseDTO;
import com.automaster.msdocumentacion.service.DocumentacionServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.MediaTypes;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Slf4j
@RestController
@RequestMapping("/api/v2/documentacion")
@Tag(name= "Documentacion", description = "Operaciones relacionadas a Documentacion con HATEOAS")
public class DocumentacionControllerV2 {

    @Autowired
    private DocumentacionServiceImpl documentacionService;

    @Autowired
    private DocumentacionModelAssembler assembler;

    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Listar documentacion con HATEOAS", description = "Muestra una lista con todo la documentacion (HATEOAS)")
    public CollectionModel<EntityModel<DocumentacionResponseDTO>> listarDocumentacion() {
        List<EntityModel<DocumentacionResponseDTO>> documentacion = documentacionService.listarTodos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());
        return CollectionModel.of(documentacion,
                linkTo(methodOn(DocumentacionControllerV2.class).listarDocumentacion()).withSelfRel());
    }

    @GetMapping(value = "/{id}", produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Buscar documentacion con HATEOAS", description = "Busca documentacion por Id (HATEOAS)")
    public EntityModel<DocumentacionResponseDTO> obtenerDocumenatcionPorId(@PathVariable Long id) {
        DocumentacionResponseDTO documentacion = documentacionService.buscarPorId(id);
        return assembler.toModel(documentacion);
    }

    @DeleteMapping(value = "/{id}", produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Eliminar documentacion por Id", description = "Elimina cualquier documentacion por su Id (HATEOAS)")
    public EntityModel<DocumentacionResponseDTO> eliminarCliente(@PathVariable Long id) {
        log.info("Petición DELETE recibida para eliminar la documentacion ID: {}", id);
        DocumentacionResponseDTO documentacion = documentacionService.buscarPorId(id);
        documentacionService.eliminarDocumenatcion(id);
        return assembler.toModel(documentacion);
    }
}
