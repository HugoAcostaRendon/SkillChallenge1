package com.methaporce.modelo;

import java.util.ArrayList;
import java.util.List;

public class GestorPelicula {
    // Colección de películas
    private List<Pelicula> peliculas;

    public GestorPelicula() {
        this.peliculas = new ArrayList<>();
    }

    // Agrega una película a la colección
    public void agregarPelicula(Pelicula pelicula) {
        peliculas.add(pelicula);
    }

    // Elimina la película con el id especificado
    public void eliminarPelicula(int id) {
        peliculas.removeIf(pelicula -> pelicula.getId() == id);
    }

    // Devuelve una lista con todas las películas
    public List<Pelicula> obtenerPeliculas() {
        return peliculas;
    }

    // Devuelve una lista con las películas disponibles
    public List<Pelicula> obtenerPeliculasDisponibles() {
        List<Pelicula> disponibles = new ArrayList<>();
        for (Pelicula pelicula : peliculas) {
            if (pelicula.isDisponible()) {
                disponibles.add(pelicula);
            }
        }
        return disponibles;
    }

    // Devuelve una lista con las películas no disponibles
    public List<Pelicula> obtenerPeliculasNoDisponibles() {
        List<Pelicula> noDisponibles = new ArrayList<>();
        for (Pelicula pelicula : peliculas) {
            if (!pelicula.isDisponible()) {
                noDisponibles.add(pelicula);
            }
        }
        return noDisponibles;
    }

    // Marca una película como disponible según el ID
    public void marcarPeliculaComoDisponible(int id) {
        for (Pelicula pelicula : peliculas) {
            if (pelicula.getId() == id) {
                pelicula.setDisponible(true);
                break;
            }
        }
    }
}
