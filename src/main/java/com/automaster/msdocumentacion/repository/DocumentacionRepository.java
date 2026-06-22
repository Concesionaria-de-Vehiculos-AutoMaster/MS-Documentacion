package com.automaster.msdocumentacion.repository;

import com.automaster.msdocumentacion.model.Documentacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentacionRepository extends JpaRepository<Documentacion, Long> {
    boolean existsByPatente(String patente);

}