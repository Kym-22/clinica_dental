package com.kimberly.clinicadental.service;

import com.kimberly.clinicadental.dto.PacienteDTO;
import com.kimberly.clinicadental.model.Paciente;
import com.kimberly.clinicadental.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    // ----------------------------------------------------------------
    // REGISTRAR PACIENTE
    // ----------------------------------------------------------------
    @Transactional
    public PacienteDTO registrarPaciente(PacienteDTO dto) {
        // 1. Mapear DTO -> Entidad
        Paciente paciente = new Paciente();
        paciente.setNombre(dto.getNombre());
        paciente.setApellido(dto.getApellido());
        paciente.setTelefono(dto.getTelefono());
        paciente.setEmail(dto.getEmail());
        // Nota: No seteamos ID porque lo genera la BD

        // 2. Guardar
        Paciente guardado = pacienteRepository.save(paciente);

        // 3. Mapear Entidad -> DTO y retornar (con el ID generado)
        return mapToDTO(guardado);
    }

    // ----------------------------------------------------------------
    // LISTAR TODOS
    // ----------------------------------------------------------------
    @Transactional(readOnly = true)
    public List<PacienteDTO> listarPacientes() {
        return pacienteRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    
    // ----------------------------------------------------------------
    // BUSCAR POR ID (Para ver detalles o editar)
    // ----------------------------------------------------------------
    @Transactional(readOnly = true)
    public PacienteDTO buscarPorId(Long id) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        return mapToDTO(paciente);
    }

    // Helper privado para mapear
    private PacienteDTO mapToDTO(Paciente p) {
        return new PacienteDTO(p.getId(), p.getNombre(), p.getApellido(), p.getTelefono(), p.getEmail());
    }
}
