package com.automaster.msdocumentacion.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DocumentacionResponseDTO {
    private Long id;
    private Long idCliente;
    private Long idVehiculo;
    private String patente;
    private String estadoPatente;
    private Boolean impuestoPagado;
    private Double montoImpuesto;
    private LocalDate fechaVencimientoImpuesto;
}