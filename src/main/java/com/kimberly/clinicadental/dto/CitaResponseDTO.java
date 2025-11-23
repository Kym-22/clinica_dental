package com.kimberly.clinicadental.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Getter @Setter 
@NoArgsConstructor @AllArgsConstructor
public class CitaResponseDTO {

    private Long id;
    private LocalDate fecha;
    private LocalTime hora;
    
    // Aquí sí devolvemos la info completa del paciente y dentista
    private PacienteDTO paciente;
    private DentistaDTO dentista;

    private List<TratamientoResponseDTO> tratamientos;
}
