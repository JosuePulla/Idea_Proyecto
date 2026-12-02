package Servicio;

import java.util.ArrayList;
import java.util.List;
import Modelo.*;
import Modelo.Enums.*;

public class CatalogoServicio {
    private List<Cuadro> cuadros = new ArrayList<>();
    private List<Horquilla> horquillas = new ArrayList<>();
    private List<Rueda> ruedas = new ArrayList<>();
    private List<Freno> frenos = new ArrayList<>();
    private List<Manubrio> manubrios = new ArrayList<>();

    public CatalogoServicio() {
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        // Cuadros
        cuadros.add(new Cuadro("Raven 29", "GW", 145.00, 1950, "Negro Mate", Rodado.R29, TipoTubo.CONICO, "MTB XC"));
        cuadros.add(new Cuadro("DJ Pro", "First", 210.00, 2250, "Verde Neón", Rodado.R26, TipoTubo.CONICO, "Dirt Jump"));
        cuadros.add(new Cuadro("Kaos Street", "Mafia Bikes", 185.00, 2400, "Morado", Rodado.R26, TipoTubo.RECTO, "Dirt Jump / Street"));
        cuadros.add(new Cuadro("Scale Alloy", "Scott", 320.00, 1780, "Gris Titanio", Rodado.R29, TipoTubo.CONICO, "MTB XC Pro"));

        // Horquillas
        horquillas.add(new Horquilla("X-Pro 32", "Suntour", 110.00, 2450, "Negro", Rodado.R29, TipoTubo.RECTO, 100));
        horquillas.add(new Horquilla("Recon Silver RL", "RockShox", 260.00, 2100, "Negro Brillante", Rodado.R29, TipoTubo.CONICO, 120));
        horquillas.add(new Horquilla("Circus Expert", "Manitou", 340.00, 2130, "Negro Mate", Rodado.R26, TipoTubo.CONICO, 100));
        horquillas.add(new Horquilla("RST Dirt RA", "RST", 135.00, 2600, "Blanco", Rodado.R26, TipoTubo.RECTO, 100));

        // Ruedas (Par)
        ruedas.add(new Rueda("MT500 29\"", "Shimano", 165.00, 2050, "Negro", Rodado.R29, 24));
        ruedas.add(new Rueda("Crossmax 29\"", "Mavic", 290.00, 1820, "Negro/Amarillo", Rodado.R29, 25));
        ruedas.add(new Rueda("DJ Heavy Duty 26\"", "Ripper", 155.00, 2200, "Rojo Anodizado", Rodado.R26, 30));
        ruedas.add(new Rueda("EX 471 Dirt 26\"", "DT Swiss", 280.00, 1980, "Negro", Rodado.R26, 25));

        // Frenos
        frenos.add(new Freno("MT200 Hidráulico", "Shimano", 55.00, 580, "Negro", TipoFreno.HIDRAULICO, 160));
        frenos.add(new Freno("Deore XT M8100", "Shimano", 195.00, 510, "Negro/Plata", TipoFreno.HIDRAULICO, 180));
        frenos.add(new Freno("BB7 Mecánico", "Avid", 75.00, 650, "Grafito", TipoFreno.MECANICO, 160));

        // Manubrios
        manubrios.add(new Manubrio("Race Face Chester", "Race Face", 45.00, 340, "Negro", 780, 35));
        manubrios.add(new Manubrio("Pro Taper Dirt", "Answer", 68.00, 310, "Dorado", 750, 50));
        manubrios.add(new Manubrio("Kore Durox", "Kore", 38.00, 360, "Azul", 760, 20));
    }

    public List<Cuadro> getCuadros() { return cuadros; }
    public List<Horquilla> getHorquillas() { return horquillas; }
    public List<Rueda> getRuedas() { return ruedas; }
    public List<Freno> getFrenos() { return frenos; }
    public List<Manubrio> getManubrios() { return manubrios; }
}