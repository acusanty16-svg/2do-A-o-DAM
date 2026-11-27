package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Provincia {
    private String codigo;
    private String nombre;
    private long poblacionProvincia;
    private Sexo sexo;
}
