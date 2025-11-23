package com.kimberly.clinicadental.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "dentistas")
@Getter @Setter @NoArgsConstructor
public class Dentista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dentista_id")
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String apellido;

    @Column(length = 100)
    private String email;

    @Column(length = 100)
    private String especialidad;

    // Relación: Un dentista tiene muchas citas
    @OneToMany(mappedBy = "dentista")
    private List<Cita> citas;
}
