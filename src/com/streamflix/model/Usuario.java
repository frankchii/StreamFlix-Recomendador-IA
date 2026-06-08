package com.streamflix.model;

public class Usuario {
    private String nombre;
    private String generoFavorito;
    private String directorFavorito;

    public Usuario(String nombre, String generoFavorito, String directorFavorito) {
        this.nombre = nombre;
        this.generoFavorito = generoFavorito;
        this.directorFavorito = directorFavorito;
    }

    public String getNombre() { return nombre; }
    public String getGeneroFavorito() { return generoFavorito; }
    public String getDirectorFavorito() { return directorFavorito; }
}
