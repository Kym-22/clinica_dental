package com.kimberly.clinicadental.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kimberly.clinicadental.dto.CitaRequestDTO;
import com.kimberly.clinicadental.dto.CitaResponseDTO;
import com.kimberly.clinicadental.dto.DentistaDTO;
import com.kimberly.clinicadental.dto.PacienteDTO;
import com.kimberly.clinicadental.dto.TratamientoRequestDTO;
import com.kimberly.clinicadental.dto.TratamientoResponseDTO;
import com.kimberly.clinicadental.model.Cita;
import com.kimberly.clinicadental.model.Dentista;
import com.kimberly.clinicadental.model.Paciente;
import com.kimberly.clinicadental.model.Tratamiento;
import com.kimberly.clinicadental.repository.CitaRepository;
import com.kimberly.clinicadental.repository.DentistaRepository;
import com.kimberly.clinicadental.repository.PacienteRepository;
import com.kimberly.clinicadental.repository.TratamientoRepository;

import lombok.RequiredArgsConstructor;

// Asegúrate de importar tus paquetes correctos aquí
// import com.tuproyecto.dto.*;
// import com.tuproyecto.entity.*;
// import com.tuproyecto.repository.*;

@Service
@RequiredArgsConstructor // Inyecta automáticamente los repositorios 'final'
public class CitaService {

    private final CitaRepository citaRepository;
    private final PacienteRepository pacienteRepository;
    private final DentistaRepository dentistaRepository;
    private final TratamientoRepository tratamientoRepository;

    // ----------------------------------------------------------------
    // 1. AGENDAR CITA (CREATE)
    // ----------------------------------------------------------------
    @Transactional // Si algo falla, hace rollback de todo
    public CitaResponseDTO agendarCita(CitaRequestDTO request) {
        
        // A. VALIDACIÓN REGLA DE NEGOCIO
        // "Un dentista no puede tener dos citas a la misma hora"
        boolean citaOcupada = citaRepository.existsByDentistaIdAndFechaAndHora(
            request.getDentistaId(), request.getFecha(), request.getHora()
        );

        if (citaOcupada) {
            throw new RuntimeException("El dentista ya tiene una cita agendada en ese horario.");
        }

        // B. BUSCAR ENTIDADES RELACIONADAS
        Paciente paciente = pacienteRepository.findById(request.getPacienteId())
            .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        Dentista dentista = dentistaRepository.findById(request.getDentistaId())
            .orElseThrow(() -> new RuntimeException("Dentista no encontrado"));

        // C. MAPEAR DTO -> ENTIDAD
        Cita nuevaCita = new Cita();
        nuevaCita.setFecha(request.getFecha());
        nuevaCita.setHora(request.getHora());
        nuevaCita.setPaciente(paciente);
        nuevaCita.setDentista(dentista);

        // D. GUARDAR
        Cita citaGuardada = citaRepository.save(nuevaCita);

        // E. CONVERTIR ENTIDAD -> RESPONSE DTO
        return mapToDTO(citaGuardada);
    }

    // ----------------------------------------------------------------
    // 2. LISTAR CITAS (READ)
    // ----------------------------------------------------------------
    @Transactional(readOnly = true)
    public List<CitaResponseDTO> listarTodas() {
        List<Cita> citas = citaRepository.findAll();
        
        // Usamos Streams para convertir la lista de Entidades a lista de DTOs
        return citas.stream()
                    .map(this::mapToDTO)
                    .collect(Collectors.toList());
    }
    
    // ----------------------------------------------------------------
    // 3. AGREGAR TRATAMIENTO A UNA CITA
    // ----------------------------------------------------------------
    @Transactional
    public TratamientoResponseDTO agregarTratamiento(TratamientoRequestDTO request) {
        // Buscar la cita
        Cita cita = citaRepository.findById(request.getCitaId())
             .orElseThrow(() -> new RuntimeException("Cita no encontrada"));

        // Crear el tratamiento
        Tratamiento tratamiento = new Tratamiento();
        tratamiento.setTratamiento(request.getTratamiento());
        tratamiento.setCita(cita);

        // Guardar
        Tratamiento tratamientoGuardado = tratamientoRepository.save(tratamiento);

        // Retornar DTO
        return new TratamientoResponseDTO(tratamientoGuardado.getId(), tratamientoGuardado.getTratamiento());
    }

    // ================================================================
    // MÉTODO PRIVADO DE MAPEO (Entity -> DTO)
    // ================================================================
    // Este método centraliza la conversión para no repetir código.
    private CitaResponseDTO mapToDTO(Cita cita) {
        CitaResponseDTO dto = new CitaResponseDTO();
        dto.setId(cita.getId());
        dto.setFecha(cita.getFecha());
        dto.setHora(cita.getHora());

        // Mapeo manual del PacienteDTO
        Paciente p = cita.getPaciente();
        PacienteDTO pacienteDTO = new PacienteDTO(p.getId(), p.getNombre(), p.getApellido(), p.getTelefono(), p.getEmail());
        dto.setPaciente(pacienteDTO);

        // Mapeo manual del DentistaDTO
        Dentista d = cita.getDentista();
        DentistaDTO dentistaDTO = new DentistaDTO(d.getId(), d.getNombre(), d.getApellido(), d.getEmail(), d.getEspecialidad());
        dto.setDentista(dentistaDTO);

        // Mapeo de tratamientos (si existen)
        if (cita.getTratamientos() != null) {
            List<TratamientoResponseDTO> tratamientosDTO = cita.getTratamientos().stream()
                .map(t -> new TratamientoResponseDTO(t.getId(), t.getTratamiento()))
                .collect(Collectors.toList());
            dto.setTratamientos(tratamientosDTO);
        }

        return dto;
    }
}
