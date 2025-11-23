package com.kimberly.clinicadental.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter @Setter 
@NoArgsConstructor @AllArgsConstructor
public class DentistaDTO {
    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private String especialidad;
}
