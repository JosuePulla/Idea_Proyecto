package Modelo;

import Modelo.Enums.TipoFreno;

public class Freno extends Componente {
    private TipoFreno tipo;
    private int diametroDiscoMm;

    public Freno(String nombre, String marca, double precio, int pesoGramos, String color,
                 TipoFreno tipo, int diametroDiscoMm) {
        super(nombre, marca, precio, pesoGramos, color);
        this.tipo = tipo;
        this.diametroDiscoMm = diametroDiscoMm;
    }

    @Override
    public String getDetalleTecnico() {
        return String.format("%s | Rotores: %dmm", tipo, diametroDiscoMm);
    }
}