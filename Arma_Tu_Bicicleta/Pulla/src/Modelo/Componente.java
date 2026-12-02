package Modelo;

public abstract class Componente {
    private String nombre;
    private String marca;
    private double precio;
    private int pesoGramos;
    private String color;

    public Componente(String nombre, String marca, double precio, int pesoGramos, String color) {
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
        this.pesoGramos = pesoGramos;
        this.color = color;
    }

    public String getNombre() { return nombre; }
    public String getMarca() { return marca; }
    public double getPrecio() { return precio; }
    public int getPesoGramos() { return pesoGramos; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public abstract String getDetalleTecnico();

    @Override
    public String toString() {
        return String.format("%-26s | %-12s | $%6.2f | %4dg | Color: %-10s | %s",
                marca + " " + nombre, getClass().getSimpleName(), precio, pesoGramos, color, getDetalleTecnico());
    }
}