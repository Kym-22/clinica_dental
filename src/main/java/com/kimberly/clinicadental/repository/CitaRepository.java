package com.kimberly.clinicadental.repository;

import com.kimberly.clinicadental.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {

    // 1. Ver todas las citas de una fecha específica (Agenda del día general)
    List<Cita> findByFecha(LocalDate fecha);

    // 2. Ver la agenda de un DENTISTA específico para una FECHA específica
    // (Select * from citas where dentista_id = ? and fecha = ?)
    List<Cita> findByDentistaIdAndFecha(Long dentistaId, LocalDate fecha);

    // 3. Ver el historial de citas de un PACIENTE
    List<Cita> findByPacienteId(Long pacienteId);

    // 4. VALIDACIÓN RÁPIDA: 
    // Este método devuelve 'true' si ya existe una cita con esa combinación.
    // Es más eficiente verificar esto antes de hacer el 'save()' para no esperar la excepción de la BD.
    boolean existsByDentistaIdAndFechaAndHora(Long dentistaId, LocalDate fecha, LocalTime hora);
}
