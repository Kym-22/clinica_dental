package com.kimberly.clinicadental.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter @Setter 
@NoArgsConstructor @AllArgsConstructor
public class PacienteDTO {
    private Long id; // Puede ser nulo al crear, pero útil al responder
    private String nombre;
    private String apellido;
    private String telefono;
    private String email;
}
