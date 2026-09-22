package org.relaciones.entidades;

public record Book(String isbn, String title, String author, int pages) implements Comparable<Book> {

    @Override
    public int compareTo(Book otro) {
        return this.title.compareToIgnoreCase(otro.title());
    }

    @Override
    public String toString() {
        return title + " de " + author + " (" + pages + ")";
    }
}