package com.georoute.model;

public record CoordenadaRecord(double latitud, double longitud) {

    public CoordenadaRecord{
        if(longitud <=-180 || longitud >=180) throw new IllegalArgumentException("Longitud inválida");

        if(latitud <=-90 || latitud >=90) throw new IllegalArgumentException("Latitud inválida");
    }

    public String toString() {
        // Devolvemos 4 decimales
        return String.format("(%.4f, %.4f)", latitud, longitud);
    }
}