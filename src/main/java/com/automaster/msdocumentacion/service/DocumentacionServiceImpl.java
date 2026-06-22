package com.automaster.msdocumentacion.service;

import com.automaster.msdocumentacion.dto.DocumentacionRequestDTO;
import com.automaster.msdocumentacion.dto.DocumentacionResponseDTO;
import com.automaster.msdocumentacion.model.Documentacion;
import com.automaster.msdocumentacion.repository.DocumentacionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class DocumentacionServiceImpl {

    @Autowired
    private DocumentacionRepository documentacionRepository;

    @Autowired
    private WebClient.Builder webClientBuilder;

    public DocumentacionResponseDTO registrarDocumentacion(DocumentacionRequestDTO request) {
        log.info("Iniciando registro de documentación para Vehiculo ID: {} y Cliente ID: {}", request.getIdVehiculo(), request.getIdCliente());

        if (documentacionRepository.existsByPatente(request.getPatente())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La patente " + request.getPatente() + " ya está registrada en el sistema.");
        }
        validarCliente(request.getIdCliente());
        validarVehiculo(request.getIdVehiculo());

        Documentacion doc = new Documentacion();
        doc.setIdCliente(request.getIdCliente());
        doc.setIdVehiculo(request.getIdVehiculo());
        doc.setPatente(request.getPatente());
        doc.setEstadoPatente(request.getEstadoPatente());
        doc.setImpuestoPagado(request.getImpuestoPagado());
        doc.setMontoImpuesto(request.getMontoImpuesto());
        doc.setFechaVencimientoImpuesto(request.getFechaVencimientoImpuesto());

        Documentacion guardada = documentacionRepository.save(doc);
        log.info("Documentación registrada exitosamente con ID: {}", guardada.getId());

        return mapearADTO(guardada);
    }

    private void validarCliente(Long idCliente) {
        log.info("Consultando MS-Clientes para verificar ID: {}", idCliente);
        try {
            webClientBuilder.build().get()
                    .uri("http://localhost:8083/api/v1/clientes/" + idCliente)
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block();
        } catch (WebClientResponseException.NotFound ex) {
            log.error("Cliente ID {} no encontrado", idCliente);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El cliente indicado no existe.");
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Servicio MS-Clientes no disponible.");
        }
    }

    private void validarVehiculo(Long idVehiculo) {
        log.info("Consultando MS-Stock para verificar ID: {}", idVehiculo);
        try {
            webClientBuilder.build().get()
                    .uri("http://localhost:8080/api/v1/stock/" + idVehiculo)
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block();
        } catch (WebClientResponseException.NotFound ex) {
            log.error("Vehículo ID {} no encontrado", idVehiculo);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El vehículo indicado no existe en el stock.");
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Servicio MS-Stock no disponible.");
        }
    }

    private DocumentacionResponseDTO mapearADTO(Documentacion doc) {
        return new DocumentacionResponseDTO(
                doc.getId(),
                doc.getIdCliente(),
                doc.getIdVehiculo(),
                doc.getPatente(),
                doc.getEstadoPatente(),
                doc.getImpuestoPagado(),
                doc.getMontoImpuesto(),
                doc.getFechaVencimientoImpuesto()
        );
    }

    public void eliminarDocumenatcion(Long id) {
        log.info("Iniciando eliminación de Documentacion con ID: {}", id);
        if (!documentacionRepository.existsById(id)) {
            log.error("Error al eliminar: Documentacion ID {} no encontrado", id);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se puede eliminar porque la Documentacion no existe.");
        }
        documentacionRepository.deleteById(id);
        log.info("Documentacion ID {} eliminado con éxito", id);
    }


    public List<DocumentacionResponseDTO> listarTodos() {
        log.info("Buscando todos los Documentacion en la base de datos");
        List<Documentacion> documentacion = documentacionRepository.findAll();
        return documentacion.stream()
                .map(this::mapearADTO)
                .collect(Collectors.toList());
    }

    public DocumentacionResponseDTO buscarPorId(Long id) {
        log.info("Consultando base de datos por documentacion con id: {}", id);
        Documentacion documentacion = documentacionRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Búsqueda fallida: No se encontró documentacion con id {}", id);
                    return new ResponseStatusException(HttpStatus.NOT_FOUND, "La documentacion no existe en los registros.");
                });
        return mapearADTO(documentacion);
    }
}