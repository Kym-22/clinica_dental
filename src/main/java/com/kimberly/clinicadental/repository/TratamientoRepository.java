package com.kimberly.clinicadental.repository;

import com.kimberly.clinicadental.model.Tratamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TratamientoRepository extends JpaRepository<Tratamiento, Long> {

    // Buscar todos los tratamientos asociados a una cita específica
    List<Tratamiento> findByCitaId(Long citaId);
    
    // (Opcional) Reporte: Buscar por tipo (Ej. cuantas "Limpieza" se han hecho)
    List<Tratamiento> findByTratamiento(String nombreTratamiento);
}
