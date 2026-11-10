package com.example.plantillasbasicas.model;

import java.time.LocalDate;

public class Pelicula {

    private String titulo;
    private String genero;
    private Float puntuacion;
    private String urlIMDB;
    private String urlPortada;
    private LocalDate fechaEstreno;

    public Pelicula(String titulo, String genero, Float puntuacion, String urlIMDB, String urlPortada, LocalDate fechaEstreno) {
        this.titulo = titulo;
        this.genero = genero;
        this.puntuacion = puntuacion;
        this.urlIMDB = urlIMDB;
        this.urlPortada = urlPortada;
        this.fechaEstreno = fechaEstreno;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Float getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(Float puntuacion) {
        this.puntuacion = puntuacion;
    }

    public String getUrlIMDB() {
        return urlIMDB;
    }

    public void setUrlIMDB(String urlIMDB) {
        this.urlIMDB = urlIMDB;
    }

    public String getUrlPortada() {
        return urlPortada;
    }

    public void setUrlPortada(String urlPortada) {
        this.urlPortada = urlPortada;
    }

    public LocalDate getFechaEstreno() {
        return fechaEstreno;
    }

    public void setFechaEstreno(LocalDate fechaEstreno) {
        this.fechaEstreno = fechaEstreno;
    }
}
