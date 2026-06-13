package com.georoute;

import com.georoute.model.Coordenada;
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


        Coordenada coordenada = new Coordenada(40.0201959, -3.6590717);
        Lugar lugar = new Lugar("Aranjuez", coordenada);

        Ruta ruta = new Ruta("Ruta 1");

        ruta.addRuta(new Lugar("Madrid", new Coordenada(45.454, 55.454)));

        ruta.addRuta(new Lugar("Sevilla", new Coordenada(55.454, 65.454)));

        System.out.println("Distancia de Madrid a Sevilla: " + ruta.calcularDistanciaTotal());
        System.out.println(" Ruta: "+ ruta.toString());
        System.out.println("Resumen: "+ruta.getResumen());


    }
}
