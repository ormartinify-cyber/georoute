package com.georoute.model;

public class Lugar {

    private String nombre;
    private Coordenada coordenadas;

    public Lugar(String nombre, Coordenada coordenadas) {
        this.nombre = nombre;
        this.coordenadas = coordenadas;
    }

    public String getNombre() {
        return nombre;
    }

    public Coordenada getCoordenadas() {
        return coordenadas;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " " + coordenadas;
    }
}
