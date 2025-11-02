package org.example.CasoPractico1;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class Caso1 {

    public static void main(String[] args) {
        // Lista de ejemplo para simular la colección de datos
        List<Alumno> listaAlumnos = Arrays.asList(
                new Alumno("Ana", 9.5, "A"),
                new Alumno("Pedro", 6.8, "B"),
                new Alumno("Carlos", 7.0, "A"),
                new Alumno("Luisa", 8.2, "C"),
                new Alumno("Javier", 5.5, "B"),
                new Alumno("Sofia", 9.0, "C"),
                new Alumno("Mateo", 7.5, "A")
        );

        System.out.println("--- Soluciones con Java Streams (Programación Funcional) ---");
        System.out.println("");

        // 1. Obtener los nombres de los alumnos aprobados (nota ≥ 7) en mayúsculas y ordenados.
        solucion1(listaAlumnos);

        System.out.println("------------------------------------------------------------------");

        // 2. Calcular el promedio general de notas.
        solucion2(listaAlumnos);

        System.out.println("------------------------------------------------------------------");

        // 3. Agrupar alumnos por curso usando Collectors.groupingBy().
        solucion3(listaAlumnos);

        System.out.println("------------------------------------------------------------------");

        // 4. Obtener los 3 mejores promedios (asumiendo 3 mejores notas individuales).
        solucion4(listaAlumnos);
    }
    public static void solucion1(List<Alumno> listaAlumnos) {
        // Pipeline: filter -> map -> sorted -> collect [cite: 25]
        List<String> nombresAprobados = listaAlumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase())
                .sorted() //
                .collect(Collectors.toList());

        System.out.println("1. Nombres de alumnos APROBADOS (>= 7), en MAYÚSCULAS y ORDENADOS:");
        System.out.println(nombresAprobados);
    }

    /**
     * Tarea 2: Calcular el promedio general de notas.
     */
    public static void solucion2(List<Alumno> listaAlumnos) {
        // Uso de DoubleStream para cálculo eficiente
        double promedioGeneral = listaAlumnos.stream()
                .mapToDouble(Alumno::getNota) // Mapea a un DoubleStream de notas
                .average() // Calcula el promedio (Operación terminal)
                .orElse(0.0);

        System.out.println("2. Promedio General de Notas:");
        // Uso de Collectors.averagingDouble(Alumno::getNota) es otra opción terminal.
        // double promedioGeneralCollector = listaAlumnos.stream().collect(Collectors.averagingDouble(Alumno::getNota));
        System.out.printf("El promedio general de notas es: %.2f%n", promedioGeneral);
    }

    /**
     * Tarea 3: Agrupar alumnos por curso usando Collectors.groupingBy().
     */
    public static void solucion3(List<Alumno> listaAlumnos) {
        // Collectors.groupingBy() es útil para agrupar y generar reportes[cite: 11, 25].
        Map<String, List<Alumno>> alumnosPorCurso = listaAlumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso)); // Agrupa por el valor retornado por getCurso()

        System.out.println("3. Alumnos Agrupados por Curso (Collectors.groupingBy()):");
        alumnosPorCurso.forEach((curso, alumnos) -> {
            System.out.println("  Curso **" + curso + "**:");
            alumnos.forEach(a -> System.out.println("    - " + a.getNombre() + " (" + a.getNota() + ")"));
        });
    }

    /**
     * Tarea 4: Obtener los 3 mejores promedios (asumiendo 3 mejores notas individuales).
     */
    public static void solucion4(List<Alumno> listaAlumnos) {
        // Pipeline: sorted -> limit -> collect
        List<Alumno> top3Notas = listaAlumnos.stream()
                // Ordena descendente por nota: de mayor a menor
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed()) // Operación intermedia: Ordenamiento
                .limit(3) // Operación intermedia: Límite
                .collect(Collectors.toList()); // Operación terminal: Recolección

        System.out.println("4. Los 3 Alumnos con las Mejores Notas:");
        top3Notas.forEach(a -> System.out.printf("  - %s (%.2f)%n", a.getNombre(), a.getNota()));
    }


}