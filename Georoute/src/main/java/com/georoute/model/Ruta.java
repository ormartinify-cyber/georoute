package com.georoute.model;

import java.util.ArrayList;
import java.util.List;

public class Ruta implements ICalculable{

    private String nombre;
    private List<Lugar> lugares = new ArrayList<>();

    public Ruta (String nombre){
        this.nombre = nombre;
    }
    @Override
    public double calcularDistanciaTotal() {
        double total = 0;
        for (int i = 0; i < lugares.size() - 1; i++) {
            Coordenada a = lugares.get(i).getCoordenadas();
            Coordenada b = lugares.get(i + 1).getCoordenadas();
            double dLat = b.getLatitud()  - a.getLatitud();
            double dLon = b.getLongitud() - a.getLongitud();
            total += Math.sqrt(dLat*dLat + dLon*dLon);
        }
        return total;
    }

    @Override
    public String getResumen() {
        return String.format("%s — %d puntos", nombre, lugares.size());
    }

    public void addRuta(Lugar lugar){
        lugares.add(lugar);
    }

    List<Lugar> getLugares(){
        // Devolvemos una copia del objeto tal como esta en ese momento
        return List.copyOf(this.lugares);
    }

    @Override
    public String toString() {
        return "Ruta{" +
                "nombre='" + nombre + '\'' +
                ", lugares=" + lugares +
                '}';
    }
}
