package com.streamflix.main;

import java.util.ArrayList;
import java.util.List;
import com.streamflix.model.Pelicula;
import com.streamflix.model.Usuario;
import com.streamflix.controller.RecomendadorController;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Sistema de Recomendacion StreamFlix ---");
        
        Usuario user = new Usuario("Carlos", "Ciencia Ficción", "Christopher Nolan");
        RecomendadorController controller = new RecomendadorController();
        
        List<Pelicula> catalogo = new ArrayList<>();
        catalogo.add(new Pelicula("Interstellar", "Ciencia Ficción", "Christopher Nolan", 169, true));
        catalogo.add(new Pelicula("Dune", "Ciencia Ficción", "Denis Villeneuve", 155, true));
        catalogo.add(new Pelicula("El Proyecto Adam", "Ciencia Ficción", "Shawn Levy", 106, false));
        catalogo.add(new Pelicula("Spider-Man", "Acción", "Jon Watts", 148, true));
        catalogo.add(new Pelicula("Pelicula Indie", "Drama", "Director X", 95, false));

        for (Pelicula peli : catalogo) {
            String resultado = controller.evaluarPelicula(peli, user, 1);
            System.out.println("- " + peli.getTitulo() + ": " + resultado);
        }
        
        System.out.println("-------------------------------------------");
    }
}
