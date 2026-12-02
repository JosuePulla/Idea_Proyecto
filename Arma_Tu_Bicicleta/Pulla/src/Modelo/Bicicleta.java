package Modelo;

import java.util.ArrayList;
import java.util.List;

import Exception.IncompatibilidadException;

public class Bicicleta {
    private String nombreProyecto;
    private Cuadro cuadro;
    private Horquilla horquilla;
    private Rueda ruedas;
    private Freno frenos;
    private Manubrio manubrio;

    public Bicicleta(String nombreProyecto) {
        this.nombreProyecto = nombreProyecto;
    }

    public String getNombreProyecto() { return nombreProyecto; }
    public Cuadro getCuadro() { return cuadro; }

    public void instalarCuadro(Cuadro nuevoCuadro) throws IncompatibilidadException {
        if (horquilla != null && horquilla.getTuboDireccion() != nuevoCuadro.getDireccion()) {
            throw new IncompatibilidadException("El tubo de la horquilla instalada (" + horquilla.getTuboDireccion()
                    + ") no encaja en la dirección de este cuadro (" + nuevoCuadro.getDireccion() + ").");
        }
        if (ruedas != null && ruedas.getRodado() != nuevoCuadro.getRodadoCompatible()) {
            throw new IncompatibilidadException("Las ruedas instaladas (" + ruedas.getRodado()
                    + ") no coinciden con el rodado del cuadro (" + nuevoCuadro.getRodadoCompatible() + ").");
        }
        this.cuadro = nuevoCuadro;
    }

    public void instalarHorquilla(Horquilla nuevaHorquilla) throws IncompatibilidadException {
        if (cuadro != null) {
            if (nuevaHorquilla.getTuboDireccion() != cuadro.getDireccion()) {
                throw new IncompatibilidadException("Incompatibilidad de dirección: el cuadro requiere tubo "
                        + cuadro.getDireccion() + ", pero la horquilla es " + nuevaHorquilla.getTuboDireccion() + ".");
            }
            if (nuevaHorquilla.getRodadoMax() != cuadro.getRodadoCompatible()) {
                throw new IncompatibilidadException("Incompatibilidad de geometría: el cuadro es aro "
                        + cuadro.getRodadoCompatible() + " y la horquilla es para aro " + nuevaHorquilla.getRodadoMax() + ".");
            }
        }
        if (ruedas != null && ruedas.getRodado() != nuevaHorquilla.getRodadoMax()) {
            throw new IncompatibilidadException("Las ruedas instaladas (" + ruedas.getRodado()
                    + ") no coinciden con el rodado de esta horquilla (" + nuevaHorquilla.getRodadoMax() + ").");
        }
        this.horquilla = nuevaHorquilla;
    }

    public void instalarRuedas(Rueda nuevasRuedas) throws IncompatibilidadException {
        if (cuadro != null && nuevasRuedas.getRodado() != cuadro.getRodadoCompatible()) {
            throw new IncompatibilidadException("El cuadro admite únicamente aro " + cuadro.getRodadoCompatible()
                    + ", no puedes montar ruedas " + nuevasRuedas.getRodado() + ".");
        }
        if (horquilla != null && nuevasRuedas.getRodado() != horquilla.getRodadoMax()) {
            throw new IncompatibilidadException("La horquilla es para aro " + horquilla.getRodadoMax()
                    + ", no admite ruedas " + nuevasRuedas.getRodado() + ".");
        }
        this.ruedas = nuevasRuedas;
    }

    public void instalarFrenos(Freno nuevosFrenos) {
        this.frenos = nuevosFrenos;
    }

    public void instalarManubrio(Manubrio nuevoManubrio) {
        this.manubrio = nuevoManubrio;
    }

    public List<Componente> getComponentesInstalados() {
        List<Componente> lista = new ArrayList<>();
        if (cuadro != null) lista.add(cuadro);
        if (horquilla != null) lista.add(horquilla);
        if (ruedas != null) lista.add(ruedas);
        if (frenos != null) lista.add(frenos);
        if (manubrio != null) lista.add(manubrio);
        return lista;
    }

    public double calcularPrecioTotal() {
        return getComponentesInstalados().stream().mapToDouble(Componente::getPrecio).sum();
    }

    public double calcularPesoTotalKg() {
        int gramos = getComponentesInstalados().stream().mapToInt(Componente::getPesoGramos).sum();
        return gramos / 1000.0;
    }

    public boolean estaCompleta() {
        return cuadro != null && horquilla != null && ruedas != null && frenos != null && manubrio != null;
    }
}