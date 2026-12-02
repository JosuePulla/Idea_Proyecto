package Modelo;

import Modelo.Enums.Rodado;
import Modelo.Enums.TipoTubo;

public class Cuadro extends Componente {
    private Rodado rodadoCompatible;
    private TipoTubo direccion;
    private String modalidad; // Dirt Jump / MTB XC / Trail

    public Cuadro(String nombre, String marca, double precio, int pesoGramos, String color,
                  Rodado rodadoCompatible, TipoTubo direccion, String modalidad) {
        super(nombre, marca, precio, pesoGramos, color);
        this.rodadoCompatible = rodadoCompatible;
        this.direccion = direccion;
        this.modalidad = modalidad;
    }

    public Rodado getRodadoCompatible() { return rodadoCompatible; }
    public TipoTubo getDireccion() { return direccion; }
    public String getModalidad() { return modalidad; }

    @Override
    public String getDetalleTecnico() {
        return String.format("Modalidad: %s | Rodado: %s | Dirección: %s", modalidad, rodadoCompatible, direccion);
    }
}