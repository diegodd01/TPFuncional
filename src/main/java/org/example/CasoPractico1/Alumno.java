package org.example.CasoPractico1;
import lombok.*;


@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Alumno {
    private String nombre;
    private double nota;
    private String curso;

    @Override
    public String toString() {
        return "Alumno{" +
                "nombre='" + nombre + '\'' +
                ", nota=" + nota +
                ", curso='" + curso + '\'' +
                '}';
    }


}
