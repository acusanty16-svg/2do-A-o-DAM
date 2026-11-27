package org.example;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "Alumno")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Alumno {
    @Id
    private UUID id;
    @Column(nullable = false, length = 20)
    private String nombre;
    @Column(nullable = false, length = 100)
    private String asignatura;
    @Column(nullable = false, length = 3)
    private double nota;

    @ManyToOne(fetch = FetchType.LAZY)
    private Tutor tutor;

    public Alumno(UUID id, String nombre, String asignatura, double nota) {
        this.id = id;
        this.nombre = nombre;
        this.asignatura = asignatura;
        this.nota = nota;
    }
}