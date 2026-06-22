package com.automaster.msdocumentacion.assemblers;


import com.automaster.msdocumentacion.controller.DocumentacionControllerV2;
import com.automaster.msdocumentacion.dto.DocumentacionResponseDTO;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class DocumentacionModelAssembler implements RepresentationModelAssembler<DocumentacionResponseDTO, EntityModel<DocumentacionResponseDTO>> {

    @Override
    public EntityModel<DocumentacionResponseDTO> toModel(DocumentacionResponseDTO documentacion) {
        return EntityModel.of(documentacion,
                linkTo(methodOn(DocumentacionControllerV2.class).obtenerDocumenatcionPorId(documentacion.getId())).withSelfRel(),
                linkTo(methodOn(DocumentacionControllerV2.class).listarDocumentacion()).withRel("documentacion"));
                //linkTo(methodOn(DocumentacionControllerV2.class).eliminarDocumenatcion(documentacion.getId())).withSelfRel();

    }

}

