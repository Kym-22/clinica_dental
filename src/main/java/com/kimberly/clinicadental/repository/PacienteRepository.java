package com.kimberly.clinicadental.repository;

import com.kimberly.clinicadental.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    // Buscar por email exacto (Retorna Optional para evitar NullPointerException)
    Optional<Paciente> findByEmail(String email);

    // Buscar por número de teléfono
    Optional<Paciente> findByTelefono(String telefono);

    // Buscar por nombre Y apellido (útil para el buscador en el frontend)
    List<Paciente> findByNombreAndApellido(String nombre, String apellido);
}
