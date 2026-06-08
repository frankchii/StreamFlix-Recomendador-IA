package com.streamflix.controller;

import com.streamflix.model.Pelicula;
import com.streamflix.model.Usuario;

public class RecomendadorController {

    public String evaluarPelicula(Pelicula peli, Usuario user, int nivel) {
        
        if (nivel == 1) {
            if (peli.getGenero().equalsIgnoreCase(user.getGeneroFavorito())) {
                return evaluarPelicula(peli, user, 2); 
            } else {
                return evaluarPelicula(peli, user, 4);
            }
        }
        
        else if (nivel == 2) {
            if (peli.getDirector().equalsIgnoreCase(user.getDirectorFavorito())) {
                return "Recomendado (Coincide genero y director)";
            } else {
                return evaluarPelicula(peli, user, 3);
            }
        }
        
        else if (nivel == 3) {
            if (peli.getDuracionMinutos() < 120) {
                return "Recomendado (Es corta, ideal para probar un director nuevo)";
            } else {
                return "No recomendado (Muy larga y no es de su director favorito)";
            }
        }
        

        else if (nivel == 4) {
            if (peli.isEsTop10()) {
                return "Recomendado (No es su genero, pero esta en el Top 10)";
            } else {
                return "Descartado (No es su genero ni es popular)";
            }
        }
        
        return "Descartado";
    }
}
