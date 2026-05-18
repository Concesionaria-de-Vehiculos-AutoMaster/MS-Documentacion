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

@Slf4j
@Service
public class DocumentacionServiceImpl {

    @Autowired
    private DocumentacionRepository documentacionRepository;

    @Autowired
    private WebClient.Builder webClientBuilder;

    public DocumentacionResponseDTO registrarDocumentacion(DocumentacionRequestDTO request) {
        log.info("Iniciando registro de documentación para Vehiculo ID: {} y Cliente ID: {}", request.getIdVehiculo(), request.getIdCliente());

        // 1. Validar que la patente no esté ya registrada
        if (documentacionRepository.existsByPatente(request.getPatente())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La patente " + request.getPatente() + " ya está registrada en el sistema.");
        }

        // 2. Validar Cliente en MS-Clientes (Asumiendo que responde en el puerto 8083)
        validarCliente(request.getIdCliente());

        // 3. Validar Vehículo en MS-Stock (Asumiendo que responde en el puerto 8080)
        validarVehiculo(request.getIdVehiculo());

        // 4. Guardar Documentación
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
                    .uri("http://localhost:8083/api/clientes/" + idCliente)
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
                    .uri("http://localhost:8080/api/stock/" + idVehiculo)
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
}