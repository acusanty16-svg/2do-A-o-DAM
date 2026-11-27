package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
public class Comunidad {
    private String codigo;
    private String nombre;
    private long poblacionTotal;
    private List<Provincia> provincias;
    private Sexo genero;

}
