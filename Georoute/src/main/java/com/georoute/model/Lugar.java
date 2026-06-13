package com.georoute.model;

public class Lugar {

    private String nombre;
    private Coordenada coordenadas;
    private CoordenadaRecord coordenadasRecord;

    public Lugar(String nombre, Coordenada coordenadas) {
        this.nombre = nombre;
        this.coordenadas = coordenadas;
    }

    public Lugar(String nombre, CoordenadaRecord coordenadasRecord) {
        this.nombre = nombre;
        this.coordenadasRecord = coordenadasRecord;
    }

    public String getNombre() {
        return nombre;
    }

    public Coordenada getCoordenadas() {
        return coordenadas;
    }

    public CoordenadaRecord getCoordenadasR() {
        return coordenadasRecord;
    }

    @Override
    public String toString() {
        // Si coordenadas es null, usamos coordenadasRecord
        if(coordenadas != null){
            return "Nombre: " + nombre + " " + coordenadas;
        } else{
            return "Nombre: " + nombre + " " + coordenadasRecord;

        }
    }

}
