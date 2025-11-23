package com.kimberly.clinicadental.controller;

import com.kimberly.clinicadental.dto.PacienteDTO;
import com.kimberly.clinicadental.service.PacienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
// Importa tus DTOs y Service aquí

@RestController
@RequestMapping("/api/pacientes")
@RequiredArgsConstructor
public class PacienteController {

    private final PacienteService pacienteService;

    @PostMapping
    public ResponseEntity<PacienteDTO> registrarPaciente(@RequestBody PacienteDTO dto) {
        PacienteDTO pacienteCreado = pacienteService.registrarPaciente(dto);
        // Retornamos estatus 201 (Created)
        return ResponseEntity.status(HttpStatus.CREATED).body(pacienteCreado);
    }

    @GetMapping
    public ResponseEntity<List<PacienteDTO>> listarPacientes() {
        return ResponseEntity.ok(pacienteService.listarPacientes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PacienteDTO> buscarPaciente(@PathVariable Long id) {
        return ResponseEntity.ok(pacienteService.buscarPorId(id));
    }
}