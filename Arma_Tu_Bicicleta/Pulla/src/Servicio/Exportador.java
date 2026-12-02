package Servicio;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import Modelo.Bicicleta;
import Modelo.Componente;

public class Exportador {

    public static String exportarCotizacion(Bicicleta bici) throws IOException {
        String nombreArchivo = "cotizacion_" + bici.getNombreProyecto().toLowerCase().replaceAll("\\s+", "_") + ".txt";
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            writer.println("====================================================================================");
            writer.println(" FICHA TÉCNICA Y COTIZACIÓN DE BICICLETA CUSTOM");
            writer.println(" Proyecto: " + bici.getNombreProyecto().toUpperCase());
            writer.println(" Fecha:    " + dtf.format(LocalDateTime.now()));
            writer.println("====================================================================================\n");

            if (bici.getComponentesInstalados().isEmpty()) {
                writer.println("No hay componentes instalados en este proyecto.");
            } else {
                for (Componente c : bici.getComponentesInstalados()) {
                    writer.println("- " + c.toString());
                }
            }

            writer.println("\n------------------------------------------------------------------------------------");
            writer.printf(" PESO TOTAL ESTIMADO:  %.2f kg%n", bici.calcularPesoTotalKg());
            writer.printf(" PRESUPUESTO TOTAL:    $%.2f USD%n", bici.calcularPrecioTotal());
            writer.println(" ESTADO DEL ARMADO:    " + (bici.estaCompleta() ? "COMPLETO (Lista para rodar)" : "INCOMPLETO (Faltan piezas)"));
            writer.println("====================================================================================");
        }
        return nombreArchivo;
    }
}