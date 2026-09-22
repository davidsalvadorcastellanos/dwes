package org.relaciones.entidades;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BookCollection {

    private List<Book> libros;

    public BookCollection(List<Book> libros) {
        this.libros = libros;
    }

    // 1. Obtener la cantidad de libros con más de 500 páginas.
    public long cantidadLibrosMasDe500Paginas() {
        long contador = 0;
        for (Book libro : libros) {
            if (libro.pages() > 500) {
                contador++;
            }
        }
        return contador;
    }

    // 2. Obtener la cantidad de libros con menos de 300 páginas.
    public long cantidadLibrosMenosDe300Paginas() {
        long contador = 0;
        for (Book libro : libros) {
            if (libro.pages() < 300) {
                contador++;
            }
        }
        return contador;
    }

    // 3. Listar el título de todos aquellos libros con más de 500 páginas.
    public List<String> titulosLibrosMasDe500Paginas() {
        List<String> resultado = new ArrayList<>();
        for (Book libro : libros) {
            if (libro.pages() > 500) {
                resultado.add(libro.title());
            }
        }
        return resultado;
    }

    // 4. Obtener el título de los 3 libros con mayor número de páginas.
    public List<String> titulosTop3LibrosMasLargos() {
        List<Book> copia = new ArrayList<>(libros);
        List<String> top3Titulos = new ArrayList<>();

        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = 0; j < copia.size() - 1 - i; j++) {
                if (copia.get(j).pages() < copia.get(j + 1).pages()) {
                    Book aux = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, aux);
                }
            }
        }

        for (int i = 0; i < copia.size() && i < 3; i++) {
            top3Titulos.add(copia.get(i).title());
        }

        return top3Titulos;
    }

    // 5. Obtener la suma total de las páginas de todos los libros.
    public int sumaTotalPaginas() {
        int suma = 0;
        for (Book libro : libros) {
            suma += libro.pages();
        }
        return suma;
    }

    // 6. Obtener todos aquellos libros que superen el promedio en cuanto a número de páginas se refiere.
    public List<Book> librosPorEncimaDelPromedioPaginas() {

        float promedio = (float) sumaTotalPaginas() / libros.size();
        List<Book> porEncima = new ArrayList<>();

        for (Book libro : libros) {
            if (libro.pages() > promedio) {
                porEncima.add(libro);
            }
        }
        return porEncima;
    }

    // 7. Obtener los autores de todos los libros, sin repetir nombres de autores.
    public Set<String> autoresSinRepetir() {
        Set<String> autores = new HashSet<>();
        for (Book libro : libros) {
            autores.add(libro.author());
        }
        return autores;
    }

    // 8. Obtener los autores que tengan más de 1 libro listado.
    public List<String> autoresConMasDeUnLibro() {
        List<String> vistos = new ArrayList<>();
        List<String> resultado = new ArrayList<>();

        for (Book libro : libros) {
            String autor = libro.author();

            if (vistos.contains(autor) && !resultado.contains(autor)) {
                resultado.add(autor);
            } else {
                vistos.add(autor);
            }
        }

        return resultado;
    }

    // 9. Obtener el libro con mayor número de páginas.
    public Book libroConMasPaginas() {

        Book libroMayor = libros.get(0);
        for (Book libro : libros) {
            if (libro.pages() > libroMayor.pages()) {
                libroMayor = libro;
            }
        }

        return libroMayor;
    }

    // 10. Obtener una colección con todos los títulos de los libros.
    public List<String> obtenerTodosLosTitulos() {
        List<String> titulos = new ArrayList<>();
        for (Book libro : libros) {
            titulos.add(libro.title());
        }
        return titulos;
    }

    // 11. Ordenar los libros alfabéticamente por título y devolver los títulos ordenados.
    public List<String> ordenarYObtenerTitulos() {
        this.libros.sort(null);
        return obtenerTodosLosTitulos();
    }
}