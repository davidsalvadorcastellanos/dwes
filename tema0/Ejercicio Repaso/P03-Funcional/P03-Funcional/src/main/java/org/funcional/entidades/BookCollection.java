package org.funcional.entidades;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class BookCollection {

    private List<Book> libros;

    public BookCollection(List<Book> libros) {
        this.libros = libros;
    }

    // 1. Obtener la cantidad de libros con más de 500 páginas.
    public long cantidadLibrosMasDe500Paginas() {
        return libros.stream()
                .filter(libro -> libro.pages() > 500)
                .count();
    }

    // 2. Obtener la cantidad de libros con menos de 300 páginas.
    public long cantidadLibrosMenosDe300Paginas() {
        return libros.stream()
                .filter(libro -> libro.pages() < 300)
                .count();
    }

    // 3. Listar el título de todos aquellos libros con más de 500 páginas.
    public List<String> titulosLibrosMasDe500Paginas() {
        return libros.stream()
                .filter(libro -> libro.pages() > 500)
                .map(Book::title)
                .collect(Collectors.toList());
    }

    // 4. Obtener el título de los 3 libros con mayor número de páginas.
    public List<String> titulosTop3LibrosMasLargos() {
        return libros.stream()
                .sorted(Comparator.comparingInt(Book::pages).reversed())
                .limit(3)
                .map(Book::title)
                .collect(Collectors.toList());
    }

    // 5. Obtener la suma total de las páginas de todos los libros.
    public int sumaTotalPaginas() {
        return libros.stream()
                .mapToInt(libro -> libro.pages())
                .sum();
    }

    // 6. Obtener todos aquellos libros que superen el promedio en cuanto a número de páginas se refiere.
    public List<Book> librosPorEncimaDelPromedioPaginas() {
        double promedioPaginas = libros.stream()
                .mapToInt(libro -> libro.pages())
                .average()
                .orElse(0.0);

        return libros.stream()
                .filter(libro -> libro.pages() > promedioPaginas)
                .collect(Collectors.toList());
    }

    // 7. Obtener los autores de todos los libros, sin repetir nombres de autores.
    public Set<String> autoresSinRepetir() {
        return libros.stream()
                .map(libro -> libro.author())
                .collect(Collectors.toSet());
    }

    // 8. Obtener los autores que tengan más de 1 libro listado.
    public List<String> autoresConMasDeUnLibro() {
        return libros.stream()
                .collect(Collectors.groupingBy(libro -> libro.author(), Collectors.counting()))
                .entrySet().stream()
                .filter(entrada -> entrada.getValue() > 1)
                .map(entrada -> entrada.getKey())
                .collect(Collectors.toList());
    }

    // 9. Obtener el libro con mayor número de páginas.
    public Book libroConMasPaginas() {
        return libros.stream()
                .max((l1, l2) -> Integer.compare(l1.pages(), l2.pages()))
                .orElse(null);
    }

    // 10. Obtener una colección con todos los títulos de los libros.
    public List<String> obtenerTodosLosTitulos() {
        return libros.stream()
                .map(libro -> libro.title())
                .collect(Collectors.toList());
    }
}