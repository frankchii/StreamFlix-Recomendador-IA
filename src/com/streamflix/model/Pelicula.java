package com.streamflix.model;

public class Pelicula {
    private String titulo;
    private String genero;
    private String director;
    private int duracionMinutos;
    private boolean esTop10;

    public Pelicula(String titulo, String genero, String director, int duracionMinutos, boolean esTop10) {
        this.titulo = titulo;
        this.genero = genero;
        this.director = director;
        this.duracionMinutos = duracionMinutos;
        this.esTop10 = esTop10;
    }

    public String getTitulo() { return titulo; }
    public String getGenero() { return genero; }
    public String getDirector() { return director; }
    public int getDuracionMinutos() { return duracionMinutos; }
    public boolean isEsTop10() { return esTop10; }
}
