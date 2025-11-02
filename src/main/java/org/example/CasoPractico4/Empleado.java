package org.example.CasoPractico4;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor

public class Empleado {
    private final String nombre;
    private final String departamento;
    private final double salario;
    private final int edad;
}
