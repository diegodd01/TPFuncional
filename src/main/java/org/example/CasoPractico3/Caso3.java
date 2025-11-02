package org.example.CasoPractico3;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
public class Caso3 {
    public static void main(String[] args) {
        List<Libro> listaLibros = Arrays.asList(
                new Libro("El Programador Pragmatico", "A. Hunt", 352, 35.99),
                new Libro("Clean Code", "R. Martin", 464, 45.00),
                new Libro("Patrones de Diseño", "E. Gamma", 420, 50.50),
                new Libro("Refactoring", "M. Fowler", 448, 40.25),
                new Libro("Head First Java", "B. Bates", 688, 30.00),
                new Libro("Java Moderno", "A. Hunt", 290, 25.75)
        );
        System.out.println("--- Soluciones Caso Práctico 3: Libros ---");
        System.out.println("");

        // 1. Listar los títulos de los libros con más de 300 páginas, ordenados alfabéticamente.
        solucion1(listaLibros);

        System.out.println("------------------------------------------------------------------");

        // 2. Calcular el promedio de páginas de todos los libros.
        solucion2(listaLibros);

        System.out.println("------------------------------------------------------------------");

        // 3. Agrupar los libros por autor y contar cuántos libros tiene cada uno.
        solucion3(listaLibros);

        System.out.println("------------------------------------------------------------------");

        // 4. Obtener el libro más caro de la lista.
        solucion4(listaLibros);
    }
    public static void solucion1(List<Libro> listaLibros) {
        // Pipeline: filter -> map -> sorted -> collect
        List<String> titulosLargosOrdenados = listaLibros.stream()
                .filter(l -> l.getPaginas() > 300) // Filtrado (páginas > 300)
                .map(Libro::getTitulo) // Mapeo a String (título)
                .sorted() // Ordena los títulos alfabéticamente
                .collect(Collectors.toList()); // Recolecta en una lista

        System.out.println("1. Títulos con más de 300 páginas, ordenados:");
        titulosLargosOrdenados.forEach(t -> System.out.println("  - " + t));
    }
    /**
     * Tarea 2: Calcular el promedio de páginas de todos los libros.
     */
    public static void solucion2(List<Libro> listaLibros) {
        // Uso de IntStream para enteros (páginas)
        double promedioPaginas = listaLibros.stream()
                .mapToInt(Libro::getPaginas) // Mapea a un IntStream de páginas
                .average() // Calcula el promedio
                .orElse(0.0); // Valor por defecto si la lista está vacía

        System.out.println("2. Promedio de Páginas de todos los libros:");
        System.out.printf("  - El promedio es de %.2f páginas.%n", promedioPaginas);
    }

    /**
     * Tarea 3: Agrupar libros por autor y contar cuántos libros tiene cada uno.
     */
    public static void solucion3(List<Libro> listaLibros) {
        // Uso de groupingBy con downstream collector Collectors.counting()
        Map<String, Long> conteoPorAutor = listaLibros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor, // Clasificador (clave: autor)
                        Collectors.counting() // Downstream collector (valor: cuenta de libros)
                ));

        System.out.println("3. Conteo de Libros por Autor (groupingBy + counting):");
        conteoPorAutor.forEach((autor, cantidad) ->
                System.out.println("  - **" + autor + "**: " + cantidad + " libro(s)")
        );
    }

    /**
     * Tarea 4: Obtener el libro más caro de la lista.
     */
    public static void solucion4(List<Libro> listaLibros) {
        // Uso de max(Comparator) para encontrar el elemento máximo
        Optional<Libro> libroMasCaro = listaLibros.stream()
                // Compara los libros por precio
                .max(Comparator.comparingDouble(Libro::getPrecio)); // Operación terminal que devuelve un Optional

        System.out.println("4. Obtener el Libro Más Caro:");

        // Manejo del Optional para la operación terminal
        libroMasCaro.ifPresentOrElse(
                libro -> System.out.printf("  - El libro más caro es: **%s** ($%.2f) por %s%n",
                        libro.getTitulo(), libro.getPrecio(), libro.getAutor()),
                () -> System.out.println("  - No se encontraron libros en la lista.")
        );
    }
}

