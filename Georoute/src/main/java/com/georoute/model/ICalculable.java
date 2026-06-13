package com.georoute.model;

public interface ICalculable {

    // Metodo para Coordenadas
    double calcularDistanciaTotal ();

    // Metodo para CoordenadaRecord
    double calcularDistanciaTotalRecord();

    // Imprimimos cuantas coordenadas hay en la ruta
    String getResumen();

}
