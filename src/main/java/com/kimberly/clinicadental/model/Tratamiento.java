package com.kimberly.clinicadental.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tratamientos")
@Getter @Setter @NoArgsConstructor
public class Tratamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tratamiento_id")
    private Long id;

    @Column(nullable = false, length = 100)
    private String tratamiento;

    // Relación Muchos a Uno: Muchos tratamientos pertenecen a una Cita
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cita_id", nullable = false)
    private Cita cita;
}
