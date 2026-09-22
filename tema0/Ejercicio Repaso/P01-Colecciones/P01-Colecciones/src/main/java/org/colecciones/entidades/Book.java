package org.colecciones.entidades;

public record Book(String isbn, String title, String author, int pages) {

    @Override
    public String toString() {
        return "'" + title + "' de " + author + " (" + pages + " pág.)";
    }
}