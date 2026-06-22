package com.automaster.msdocumentacion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DocumentacionRequestDTO {

    @NotNull(message = "El ID del cliente es obligatorio")
    private Long idCliente;

    @NotNull(message = "El ID del vehículo es obligatorio")
    private Long idVehiculo;

    @NotBlank(message = "La patente es obligatoria")
    private String patente;

    @NotBlank(message = "El estado de la patente es obligatorio")
    private String estadoPatente;

    @NotNull(message = "Debe indicar si el impuesto está pagado")
    private Boolean impuestoPagado;

    @NotNull(message = "El monto del impuesto es obligatorio")
    @PositiveOrZero(message = "El monto no puede ser negativo")
    private Double montoImpuesto;

    @NotNull(message = "La fecha de vencimiento es obligatoria")
    private LocalDateTime fechaVencimientoImpuesto;
}