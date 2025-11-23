package com.kimberly.clinicadental.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "citas", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"dentista_id", "fecha", "hora"})
})
@Getter @Setter @NoArgsConstructor
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cita_id")
    private Long id;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false)
    private LocalTime hora;

    // Relación Muchos a Uno: Muchas citas pertenecen a un Paciente
    @ManyToOne(fetch = FetchType.LAZY) 
    @JoinColumn(name = "paciente_id", nullable = false)
    private Paciente paciente;

    // Relación Muchos a Uno: Muchas citas pertenecen a un Dentista
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dentista_id", nullable = false)
    private Dentista dentista;

    // Relación Uno a Muchos: Una cita puede tener varios tratamientos (o uno solo)
    @OneToMany(mappedBy = "cita", cascade = CascadeType.ALL)
    private List<Tratamiento> tratamientos;
}
