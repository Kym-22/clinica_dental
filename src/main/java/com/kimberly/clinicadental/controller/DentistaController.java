package com.kimberly.clinicadental.controller;

import com.kimberly.clinicadental.dto.DentistaDTO;
import com.kimberly.clinicadental.service.DentistaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dentistas")
@RequiredArgsConstructor
public class DentistaController {

    private final DentistaService dentistaService;

    @PostMapping
    public ResponseEntity<DentistaDTO> registrarDentista(@RequestBody DentistaDTO dto) {
        DentistaDTO dentistaCreado = dentistaService.registrarDentista(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(dentistaCreado);
    }

    @GetMapping
    public ResponseEntity<List<DentistaDTO>> listarDentistas() {
        return ResponseEntity.ok(dentistaService.listarDentistas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DentistaDTO> buscarDentista(@PathVariable Long id) {
        return ResponseEntity.ok(dentistaService.buscarPorId(id));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<DentistaDTO>> buscarPorEspecialidad(@RequestParam String especialidad) {
        // GET /api/dentistas/buscar?especialidad=Ortodoncia
        return ResponseEntity.ok(dentistaService.listarPorEspecialidad(especialidad));
    }
}
