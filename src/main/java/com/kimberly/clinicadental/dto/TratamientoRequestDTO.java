package com.kimberly.clinicadental.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class TratamientoRequestDTO {
    private Long citaId;
    private String tratamiento; // Ej: "Limpieza profunda"
}
