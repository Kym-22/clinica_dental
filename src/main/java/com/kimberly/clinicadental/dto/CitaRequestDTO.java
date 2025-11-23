package com.kimberly.clinicadental.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter @Setter 
@NoArgsConstructor @AllArgsConstructor
public class CitaRequestDTO {
    private Long pacienteId;
    private Long dentistaId;
    private LocalDate fecha;
    private LocalTime hora;
}

