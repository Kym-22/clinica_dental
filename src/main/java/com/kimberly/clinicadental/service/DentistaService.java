package com.kimberly.clinicadental.service;

import com.kimberly.clinicadental.dto.DentistaDTO;
import com.kimberly.clinicadental.model.Dentista;
import com.kimberly.clinicadental.repository.DentistaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DentistaService {

    private final DentistaRepository dentistaRepository;

    // ----------------------------------------------------------------
    // REGISTRAR DENTISTA
    // ----------------------------------------------------------------
    @Transactional
    public DentistaDTO registrarDentista(DentistaDTO dto) {
        Dentista dentista = new Dentista();
        dentista.setNombre(dto.getNombre());
        dentista.setApellido(dto.getApellido());
        dentista.setEmail(dto.getEmail());
        dentista.setEspecialidad(dto.getEspecialidad());

        Dentista guardado = dentistaRepository.save(dentista);

        return mapToDTO(guardado);
    }

    // ----------------------------------------------------------------
    // LISTAR TODOS
    // ----------------------------------------------------------------
    @Transactional(readOnly = true)
    public List<DentistaDTO> listarDentistas() {
        return dentistaRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    
    // ----------------------------------------------------------------
    // BUSCAR POR ID
    // ----------------------------------------------------------------
    @Transactional(readOnly = true)
    public DentistaDTO buscarPorId(Long id) {
        Dentista dentista = dentistaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dentista no encontrado"));
        return mapToDTO(dentista);
    }

    // Helper privado para mapear
    private DentistaDTO mapToDTO(Dentista d) {
        return new DentistaDTO(d.getId(), d.getNombre(), d.getApellido(), d.getEmail(), d.getEspecialidad());
    }

    // Método para filtrar
    public List<DentistaDTO> listarPorEspecialidad(String especialidad) {

        // USANDO EL MÉTODO EXTRA:
        List<Dentista> especialistas = dentistaRepository.findByEspecialidad(especialidad);

        // Convertimos la lista de Entidades a DTOs
        return especialistas.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
}
