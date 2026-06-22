package com.automaster.msdocumentacion.config;
import com.automaster.msdocumentacion.model.Documentacion;
import com.automaster.msdocumentacion.model.*;
import com.automaster.msdocumentacion.repository.DocumentacionRepository;
import com.automaster.msdocumentacion.repository.*;
import lombok.extern.slf4j.Slf4j;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;


@Slf4j
@Profile("test")
@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private DocumentacionRepository documentoRepository;

    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();
        Random random = new Random();

        log.info("Generando datos falsos para VehiculoDocumento");

        for (int i = 0; i < 30; i++) {
            Documentacion documento = new Documentacion();

            documento.setIdCliente((long) faker.number().numberBetween(1, 100));
            documento.setIdVehiculo((long) faker.number().numberBetween(1, 100));
            documento.setPatente(faker.regexify("[A-Z]{4}[0-9]{2}"));
            documento.setEstadoPatente(faker.options().option("AL DIA", "ATRASADA", "EN TRAMITE"));
            documento.setImpuestoPagado(faker.bool().bool());
            documento.setMontoImpuesto(faker.number().randomDouble(1, 1000, 5000));
            LocalDateTime fechaVencimiento = LocalDateTime.now()
                    .plusDays(faker.number().numberBetween(-30, 365))
                    .plusHours(faker.number().numberBetween(0, 23))
                    .plusMinutes(faker.number().numberBetween(0, 59));
            documento.setFechaVencimientoImpuesto(fechaVencimiento);

            documentoRepository.save(documento);
        }

        log.info("Datos de prueba generados con exito");
    }
}