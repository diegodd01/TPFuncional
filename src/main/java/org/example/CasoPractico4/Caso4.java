package org.example.CasoPractico4;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
public class Caso4 {
    public static void main(String[] args) {
        // Lista de ejemplo de Empleados
        List<Empleado> listaEmpleados = Arrays.asList(
                new Empleado("Elena", "Ventas", 2500.00, 28),
                new Empleado("David", "IT", 3200.00, 35),
                new Empleado("Sofía", "Ventas", 1800.00, 22),
                new Empleado("Andrés", "IT", 2100.00, 40),
                new Empleado("Laura", "RRHH", 1950.00, 25),
                new Empleado("Miguel", "IT", 3500.00, 31)
        );

        System.out.println("--- Soluciones Caso Práctico 4: Empleados ---");
        System.out.println("");

        // 1. Obtener la lista de empleados cuyo salario sea mayor a 2000, ordenados por salario descendente.
        solucion1(listaEmpleados);

        System.out.println("------------------------------------------------------------------");

        // 2. Calcular el salario promedio general.
        solucion2(listaEmpleados);

        System.out.println("------------------------------------------------------------------");

        // 3. Agrupar los empleados por departamento y calcular la suma de salarios de cada uno.
        solucion3(listaEmpleados);

        System.out.println("------------------------------------------------------------------");

        // 4. Obtener los nombres de los 2 empleados más jóvenes.
        solucion4(listaEmpleados);
    }

    /**
     * Tarea 1: Empleados con salario > 2000, ordenados por salario descendente.
     */
    public static void solucion1(List<Empleado> listaEmpleados) {
        // Pipeline: filter -> sorted -> collect
        List<Empleado> empleadosSalarioAlto = listaEmpleados.stream()
                .filter(e -> e.getSalario() > 2000) // Aplicar filtro de salario
                // Ordena usando Comparator: compara salario y revierte el orden (descendente)
                .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
                .collect(Collectors.toList());

        System.out.println("1. Empleados con salario > $2000, ordenados descendentemente:");
        empleadosSalarioAlto.forEach(e -> System.out.printf("  - %s (%s): $%.2f%n", e.getNombre(), e.getDepartamento(), e.getSalario()));
    }

    /**
     * Tarea 2: Calcular el salario promedio general.
     */
    public static void solucion2(List<Empleado> listaEmpleados) {
        // Opción 1: Usando DoubleStream y average()
        double promedioGeneral = listaEmpleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average()
                .orElse(0.0);

        // Opción 2: Usando el collector averagingDouble
        // double promedioGeneral = listaEmpleados.stream().collect(Collectors.averagingDouble(Empleado::getSalario));

        System.out.println("2. Salario Promedio General:");
        System.out.printf("  - El salario promedio es: $%.2f%n", promedioGeneral);
    }

    /**
     * Tarea 3: Agrupar por departamento y calcular la suma de salarios (summingDouble).
     */
    public static void solucion3(List<Empleado> listaEmpleados) {
        // Uso de groupingBy con downstream collector Collectors.summingDouble()
        Map<String, Double> sumaSalariosPorDepto = listaEmpleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento, // Clasificador (clave: departamento)
                        Collectors.summingDouble(Empleado::getSalario) // Downstream collector (valor: suma de salarios)
                ));

        System.out.println("3. Suma de Salarios por Departamento (groupingBy + summingDouble):");
        sumaSalariosPorDepto.forEach((depto, suma) ->
                System.out.printf("  - **%s**: Suma total de salarios $%.2f%n", depto, suma)
        );
    }

    /**
     * Tarea 4: Obtener los nombres de los 2 empleados más jóvenes.
     */
    public static void solucion4(List<Empleado> listaEmpleados) {
        // Pipeline: sorted -> limit -> map -> collect
        List<String> nombresJovenes = listaEmpleados.stream()
                // Ordena ascendente por edad: el más joven primero
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                .limit(2) // Limita a los 2 primeros (los 2 más jóvenes)
                .map(Empleado::getNombre) // Mapea solo al nombre
                .collect(Collectors.toList()); // Recolecta los 2 nombres

        System.out.println("4. Nombres de los 2 Empleados Más Jóvenes:");
        System.out.println("  - " + nombresJovenes.get(0) + " (Más joven)");
        System.out.println("  - " + nombresJovenes.get(1));
    }
}
