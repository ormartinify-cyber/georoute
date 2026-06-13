package com.georoute;

import com.georoute.model.CoordenadaRecord;
import com.georoute.model.Lugar;
import com.georoute.model.Ruta;

/*
GeoRoute — punto de entrada de la aplicación.
        */
public class Georoute {
    public static void main(String[] args) {
        String  nombreApp = "GeoRoute";
        int     version   = 1;
        System.out.printf("=== %s v%d ===%n", nombreApp, version);
        System.out.println();

        Ruta ruta = new Ruta("Madrid-Sevilla");

        // Usando la clase Coordenadas
//        ruta.addRuta(new Lugar("Madrid", new Coordenada(40.41831, -3.70275)));
//        ruta.addRuta(new Lugar("Sevilla", new Coordenada(37.38283, -5.97317)));
//        System.out.println("Distancia de Madrid a Sevilla: " + ruta.calcularDistanciaTotal());

        // Usando la clase CoordenadasRecord
        ruta.addRuta(new Lugar("Madrid", new CoordenadaRecord(40.41831, -3.70275)));
        ruta.addRuta(new Lugar("Sevilla", new CoordenadaRecord(37.38283, -5.97317)));
        System.out.println("Distancia de Madrid a Sevilla: " + ruta.calcularDistanciaTotalRecord());

        System.out.println("Ruta: "+ ruta);
        System.out.println("Resumen: "+ruta.getResumen());


    }
}
