package org.example;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "Tutor")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tutor {
    @Id
    private UUID id;
    @Column(nullable = false, length = 20, unique = true)
    private String nombre;
    @Column(nullable = false, length = 20, unique = true)
    private String apellidos;
}
