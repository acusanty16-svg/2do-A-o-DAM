package com.example.biblioteca.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "libros")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String titulo;
    private String genero;
    private int anioPublicacion;
    private double precio;
    private boolean disponible;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "autor_id")
    private Autor autor;

    public Libro(String titulo, String genero, int anioPublicacion, double precio, boolean disponible) {
        this.titulo = titulo;
        this.genero = genero;
        this.anioPublicacion = anioPublicacion;
        this.precio = precio;
        this.disponible = disponible;
    }
    public Libro(String titulo, String genero, int anioPublicacion, double precio, boolean disponible, Autor autor) {
        this.titulo = titulo;
        this.genero = genero;
        this.anioPublicacion = anioPublicacion;
        this.precio = precio;
        this.disponible = disponible;
        this.autor = autor;
    }

    @Override
    public String toString() {
        return titulo;
    }
}