package com.kimberly.clinicadental.repository;

import com.kimberly.clinicadental.model.Dentista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface DentistaRepository extends JpaRepository<Dentista, Long> {

    Optional<Dentista> findByEmail(String email);

    // Traer todos los dentistas de una especialidad específica
    List<Dentista> findByEspecialidad(String especialidad);
}
