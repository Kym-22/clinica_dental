package com.kimberly.clinicadental.controller;

import com.kimberly.clinicadental.dto.CitaRequestDTO;
import com.kimberly.clinicadental.dto.CitaResponseDTO;
import com.kimberly.clinicadental.dto.TratamientoRequestDTO;
import com.kimberly.clinicadental.dto.TratamientoResponseDTO;
import com.kimberly.clinicadental.service.CitaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
@RequiredArgsConstructor
public class CitaController {

    private final CitaService citaService;

    // 1. Agendar una nueva cita
    // POST http://localhost:8080/api/citas
    @PostMapping
    public ResponseEntity<CitaResponseDTO> agendarCita(@RequestBody @Valid CitaRequestDTO request) {
        CitaResponseDTO citaCreada = citaService.agendarCita(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(citaCreada);
    }

    // 2. Listar todas las citas (Ver agenda)
    // GET http://localhost:8080/api/citas
    @GetMapping
    public ResponseEntity<List<CitaResponseDTO>> listarCitas() {
        return ResponseEntity.ok(citaService.listarTodas());
    }

    // 3. Agregar tratamiento a una cita existente
    // POST http://localhost:8080/api/citas/tratamientos
    @PostMapping("/tratamientos")
    public ResponseEntity<TratamientoResponseDTO> agregarTratamiento(@RequestBody @Valid TratamientoRequestDTO request) {
        TratamientoResponseDTO tratamientoCreado = citaService.agregarTratamiento(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(tratamientoCreado);
    }
}
