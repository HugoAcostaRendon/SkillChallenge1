package com.methaporce.vista;

import com.methaporce.modelo.GestorPelicula;
import com.methaporce.modelo.Pelicula;

public class Main {
    public static void main(String[] args) {
        // 1. Crear el gestor
        GestorPelicula gestor = new GestorPelicula();

        // 2. Crear instancias de películas
        Pelicula p1 = new Pelicula(1, "Inception", true);
        Pelicula p2 = new Pelicula(2, "Interstellar", false);
        Pelicula p3 = new Pelicula(3, "The Dark Knight", false);
        Pelicula p4 = new Pelicula(4, "Oppenheimer", true);

        // 3. Agregarlas al gestor
        gestor.agregarPelicula(p1);
        gestor.agregarPelicula(p2);
           gestor.agregarPelicula(p3);
        gestor.agregarPelicula(p4);

        System.out.println("--- Lista de películas inicial ---");
        for (Pelicula p : gestor.obtenerPeliculas()) {
            System.out.println(p);
        }

        // 1. Eliminar una película ID 4
        gestor.eliminarPelicula(4);
        System.out.println("\n--- Película con ID 4 eliminada ---");

        // 2. Marcar una película como activa/disponible ID 2
        gestor.marcarPeliculaComoDisponible(2);
        System.out.println("\n--- Película con ID 2 marcada como disponible ---");

        // 3. Mostrar la lista de películas no disponibles
        System.out.println("\n--- Lista de películas NO disponibles ---");
        for (Pelicula p : gestor.obtenerPeliculasNoDisponibles()) {
            System.out.println(p);
        }
    }
}