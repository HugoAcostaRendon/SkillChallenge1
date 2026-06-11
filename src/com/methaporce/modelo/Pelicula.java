package com.methaporce.modelo;

public class Pelicula {
    private int id;
    private String nombre;
    private boolean disponible;

    // Constructor para inicializar la película
    public Pelicula(int id, String nombre, boolean disponible) {
        this.id = id;
        this.nombre = nombre;
        this.disponible = disponible;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Imprimir la pleicula
    @Override
    public String toString() {
        return "Pelicula [ID=" + id + ", Nombre='" + nombre + "', Disponible=" + disponible + "]";
    }
}