package Modelo;

public class Manubrio extends Componente {
    private int anchoMm;
    private int elevacionMm;

    public Manubrio(String nombre, String marca, double precio, int pesoGramos, String color,
                    int anchoMm, int elevacionMm) {
        super(nombre, marca, precio, pesoGramos, color);
        this.anchoMm = anchoMm;
        this.elevacionMm = elevacionMm;
    }

    @Override
    public String getDetalleTecnico() {
        return String.format("Ancho: %dmm | Rise: %dmm", anchoMm, elevacionMm);
    }
}