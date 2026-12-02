package Modelo;

import Modelo.Enums.Rodado;

public class Rueda extends Componente {
    private Rodado rodado;
    private int anchoInternoMm;

    public Rueda(String nombre, String marca, double precio, int pesoGramos, String color,
                 Rodado rodado, int anchoInternoMm) {
        super(nombre, marca, precio, pesoGramos, color);
        this.rodado = rodado;
        this.anchoInternoMm = anchoInternoMm;
    }

    public Rodado getRodado() { return rodado; }

    @Override
    public String getDetalleTecnico() {
        return String.format("Par de ruedas | Aro: %s | Ancho interno: %dmm", rodado, anchoInternoMm);
    }
}