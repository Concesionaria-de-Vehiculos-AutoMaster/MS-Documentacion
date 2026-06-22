package com.automaster.msdocumentacion.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "documentacion")
@Data
public class Documentacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long idCliente;

    @Column(nullable = false)
    private Long idVehiculo;

    @Column(nullable = false, length = 10)
    private String patente;

    @Column(nullable = false, length = 20)
    private String estadoPatente; // Ej: "AL DIA", "ATRASADA", "EN TRAMITE"

    @Column(nullable = false)
    private Boolean impuestoPagado;

    @Column(nullable = false)
    private Double montoImpuesto;

    @Column(nullable = false)
    private LocalDateTime fechaVencimientoImpuesto;
}