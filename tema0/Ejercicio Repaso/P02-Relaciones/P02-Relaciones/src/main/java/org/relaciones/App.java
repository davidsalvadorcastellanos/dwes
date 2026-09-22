package org.relaciones;

import org.relaciones.entidades.Book;
import org.relaciones.entidades.BookCollection;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App
{
    public static void main( String[] args )
    {
        List<Book> libros = new ArrayList<>();

        libros.add(new Book("9788422616337", "El Señor de los Anillos", "J.R.R. Tolkien", 800));
        libros.add(new Book("9788445077528", "El Hobbit", "J.R.R. Tolkien", 350));
        libros.add(new Book("9788466316781", "Cabo Trafalgar", "Arturo Pérez Reverte", 320));
        libros.add(new Book("9788493975074", "El corazón de la piedra", "José María García López", 560));
        libros.add(new Book("9788493291488", "Salmos de vísperas", "Esteban Hernández Castelló", 95));
        libros.add(new Book("9788420685625", "La música en las catedrales españolas del Siglo de Oro", "Robert Stevenson", 600));
        libros.add(new Book("9788423913077", "Luces de bohemia", "Ramón del Valle-Inclán", 296));
        libros.add(new Book("9788448031121", "Contando atardeceres", "La vecina rubia", 528));
        libros.add(new Book("9781529342079", "The Master: The Brilliant Career of Roger Federer", "Christopher Clarey", 456));
        libros.add(new Book("9788408264385", "La teoría de los archipiélagos", "Alice Kellen", 300));
        libros.add(new Book("9788423362479", "Esperando al diluvio", "Dolores Redondo", 576));
        libros.add(new Book("9788466367349", "El italiano", "Arturo Pérez Reverte", 400));
        libros.add(new Book("9788466359290", "Línea de fuego", "Arturo Pérez Reverte", 688));

        BookCollection coleccion = new BookCollection(libros);
        Scanner teclado = new Scanner(System.in);
        int opcion;
        boolean bucle = true;

        while (bucle) {
            System.out.println("1. Obtener la cantidad de libros con más de 500 páginas.");
            System.out.println("2. Obtener la cantidad de libros con menos de 300 páginas.");
            System.out.println("3. Listar el título de todos aquellos libros con más de 500 páginas.");
            System.out.println("4. Obtener el título de los 3 libros con mayor número de páginas.");
            System.out.println("5. Obtener la suma total de las páginas de todos los libros.");
            System.out.println("6. Obtener todos aquellos libros que superen el promedio en cuanto a número de páginas se refiere.");
            System.out.println("7. Obtener los autores de todos los libros, sin repetir nombres de autores.");
            System.out.println("8. Obtener los autores que tengan más de 1 libro listado.");
            System.out.println("9. Obtener el libro con mayor número de páginas.");
            System.out.println("10. Obtener una colección con todos los títulos de los libros.");
            System.out.println("11. Ordenar alfabéticamente los libros.");
            System.out.println("0. Salir");

            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Total: " + coleccion.cantidadLibrosMasDe500Paginas());
                    break;
                case 2:
                    System.out.println("Total: " + coleccion.cantidadLibrosMenosDe300Paginas());
                    break;
                case 3:
                    System.out.println("Títulos: " + coleccion.titulosLibrosMasDe500Paginas());
                    break;
                case 4:
                    System.out.println("Top 3: " + coleccion.titulosTop3LibrosMasLargos());
                    break;
                case 5:
                    System.out.println("Suma de páginas: " + coleccion.sumaTotalPaginas());
                    break;
                case 6:
                    System.out.println("Por encima de la media: " + coleccion.librosPorEncimaDelPromedioPaginas());
                    break;
                case 7:
                    System.out.println("Autores: " + coleccion.autoresSinRepetir());
                    break;
                case 8:
                    System.out.println("Autores : " + coleccion.autoresConMasDeUnLibro());
                    break;
                case 9:
                    System.out.println("Libro más largo: " + coleccion.libroConMasPaginas());
                    break;
                case 10:
                    System.out.println("Todos los títulos: " + coleccion.obtenerTodosLosTitulos());
                    break;
                case 11:
                    System.out.println("Libros ordenados : " + coleccion.ordenarYObtenerTitulos());
                    break;
                case 0:
                    bucle = false;
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        }

        teclado.close();
    }
}