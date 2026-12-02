package Modelo;

import Modelo.Enums.Rodado;
import Modelo.Enums.TipoTubo;

public class Horquilla extends Componente {
    private Rodado rodadoMax;
    private TipoTubo tuboDireccion;
    private int recorridoMm;

    public Horquilla(String nombre, String marca, double precio, int pesoGramos, String color,
                     Rodado rodadoMax, TipoTubo tuboDireccion, int recorridoMm) {
        super(nombre, marca, precio, pesoGramos, color);
        this.rodadoMax = rodadoMax;
        this.tuboDireccion = tuboDireccion;
        this.recorridoMm = recorridoMm;
    }

    public Rodado getRodadoMax() { return rodadoMax; }
    public TipoTubo getTuboDireccion() { return tuboDireccion; }
    public int getRecorridoMm() { return recorridoMm; }

    @Override
    public String getDetalleTecnico() {
        return String.format("Recorrido: %dmm | Rodado: %s | Tubo: %s", recorridoMm, rodadoMax, tuboDireccion);
    }
}