package org.example.CasoPractico2;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class Caso2 {
    public static void main(String[] args) {
        // Lista de ejemplo de Productos
        List<Producto> listaProductos = Arrays.asList(
                new Producto("Laptop Pro", "Electronica", 1200.00, 10),
                new Producto("Teclado Mecánico", "Electronica", 95.50, 25),
                new Producto("Libro Java", "Libros", 45.99, 50),
                new Producto("Monitor 4K", "Electronica", 450.75, 5),
                new Producto("Mouse Inalámbrico", "Electronica", 35.00, 40),
                new Producto("Juego de Ollas", "Hogar", 150.00, 15)
        );

        System.out.println("--- Soluciones Caso Práctico 2: Productos ---");
        System.out.println("");

        // 1. Listar los productos con precio mayor a 100, ordenados por precio descendente.
        solucion1(listaProductos);

        System.out.println("------------------------------------------------------------------");

        // 2. Agrupar productos por categoría y calcular el stock total.
        solucion2(listaProductos);

        System.out.println("------------------------------------------------------------------");

        // 3. Generar un String separando con ";" cada producto que contenga nombre y precio, usando map + collect(joining).
        solucion3(listaProductos);

        System.out.println("------------------------------------------------------------------");

        // 4. Calcular el precio promedio general y por categoría.
        solucion4(listaProductos);
    }

    /**
     * Tarea 1: Listar productos con precio > 100, ordenados por precio descendente.
     */
    public static void solucion1(List<Producto> listaProductos) {
        // Pipeline: filter -> sorted -> collect
        List<Producto> productosCarosOrdenados = listaProductos.stream()
                .filter(p -> p.getPrecio() > 100) // Filtra por precio mayor a 100
                // Ordena usando Comparator: compara precio y revierte el orden (descendente)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .collect(Collectors.toList());

        System.out.println("1. Productos con precio > $100, ordenados descendentemente:");
        productosCarosOrdenados.forEach(p -> System.out.printf("  - %s: $%.2f%n", p.getNombre(), p.getPrecio()));
    }

    /**
     * Tarea 2: Agrupar productos por categoría y calcular el stock total.
     */
    public static void solucion2(List<Producto> listaProductos) {
        // Uso de downstream collector: groupingBy + summingInt.
        Map<String, Integer> stockTotalPorCategoria = listaProductos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria, // Clasificador (clave del Map)
                        Collectors.summingInt(Producto::getStock) // Downstream collector (valor del Map: suma de stocks)
                ));

        System.out.println("2. Stock Total por Categoría:");
        stockTotalPorCategoria.forEach((categoria, totalStock) ->
                System.out.println("  - Categoría **" + categoria + "** - Stock Total: " + totalStock)
        );
    }

    /**
     * Tarea 3: Generar un String separando con ";" (nombre y precio) usando map + collect(joining).
     */
    public static void solucion3(List<Producto> listaProductos) {
        // Pipeline: map -> collect(joining)
        String reporteString = listaProductos.stream()
                // Transforma cada Producto en un String con el formato deseado
                .map(p -> String.format("%s (%.2f)", p.getNombre(), p.getPrecio()))
                // Concatena todos los Strings resultantes, separados por ";"
                .collect(Collectors.joining("; "));

        System.out.println("3. Reporte de Productos (Nombre y Precio), separados por ';':");
        System.out.println(reporteString);
    }

    /**
     * Tarea 4: Calcular el precio promedio general y por categoría.
     */
    public static void solucion4(List<Producto> listaProductos) {
        // Promedio General (similar a la Tarea 2 del Caso 1)
        double promedioGeneral = listaProductos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0.0);

        // Promedio por Categoría (groupingBy + averagingDouble)
        Map<String, Double> promedioPorCategoria = listaProductos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria, // Clasificador
                        Collectors.averagingDouble(Producto::getPrecio) // Downstream collector
                ));

        System.out.println("4. Precios Promedio:");
        System.out.printf("  - Promedio General: $%.2f%n", promedioGeneral);

        System.out.println("  - Promedio por Categoría:");
        promedioPorCategoria.forEach((categoria, promedio) ->
                System.out.printf("    * %s: $%.2f%n", categoria, promedio)
        );
    }
}
