package com.georoute.model;

public class Coordenada {

    private final double longitud;
    private final double latitud;

    public Coordenada(double latitud, double longitud) {
        if(longitud <=-180 || longitud >=180){
            throw new IllegalArgumentException("Longitud inválida");
        }

        if(latitud <=-90 || latitud >=90){
            throw new IllegalArgumentException("Latitud inválida");
        }

        this.longitud = longitud;
        this.latitud  = latitud;

    }

    public double getLongitud() {
        return longitud;
    }

    public double getLatitud() {
        return latitud;
    }

    @Override
    public String toString() {
        // Devolvemos 4 decimales
        return String.format("(%.4f, %.4f)", latitud, longitud);
    }
}
