import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import Exception.IncompatibilidadException;
import Modelo.*;
import Servicio.CatalogoServicio;
import Servicio.Exportador;

public class App {
    private static final Scanner scanner = new Scanner(System.in);
    private static final CatalogoServicio catalogo = new CatalogoServicio();
    private static Bicicleta biciActual;

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   ARMADOR DE BICICLETAS CUSTOM (JAVA)    ");
        System.out.println("==========================================");
        System.out.print("Ingresa un nombre para tu proyecto de bici: ");
        String nombre = scanner.nextLine().trim();
        if (nombre.isEmpty()) nombre = "Mi Bici Custom";

        biciActual = new Bicicleta(nombre);

        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Selecciona una opción: ");

            switch (opcion) {
                case 1 -> seleccionarCuadro();
                case 2 -> seleccionarHorquilla();
                case 3 -> seleccionarRuedas();
                case 4 -> seleccionarFrenos();
                case 5 -> seleccionarManubrio();
                case 6 -> mostrarEstadoActual();
                case 7 -> exportarArchivo();
                case 8 -> reiniciarProyecto();
                case 0 -> System.out.println("\nSaliendo del simulador. ¡Buenas rodadas!");
                default -> System.out.println("\n[!] Opción no válida. Intenta de nuevo.");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n------------------------------------------");
        System.out.printf(" PROYECTO: %-20s | Total: $%.2f | Peso: %.2f kg%n",
                biciActual.getNombreProyecto(), biciActual.calcularPrecioTotal(), biciActual.calcularPesoTotalKg());
        System.out.println("------------------------------------------");
        System.out.println("1. Elegir Cuadro");
        System.out.println("2. Elegir Horquilla de Suspensión");
        System.out.println("3. Elegir Par de Ruedas");
        System.out.println("4. Elegir Frenos");
        System.out.println("5. Elegir Manubrio");
        System.out.println("6. Ver Ficha Técnica Actual");
        System.out.println("7. Exportar Cotización a archivo (.txt)");
        System.out.println("8. Iniciar nuevo proyecto desde cero");
        System.out.println("0. Salir");
    }

    private static void seleccionarCuadro() {
        Cuadro elegido = elegirDeLista("CUADROS DISPONIBLES", catalogo.getCuadros());
        if (elegido == null) return;
        personalizarColor(elegido);
        try {
            biciActual.instalarCuadro(elegido);
            System.out.println("[OK] Cuadro instalado correctamente.");
        } catch (IncompatibilidadException e) {
            System.out.println("\n[ERROR DE COMPATIBILIDAD] " + e.getMessage());
        }
    }

    private static void seleccionarHorquilla() {
        Horquilla elegida = elegirDeLista("HORQUILLAS DISPONIBLES", catalogo.getHorquillas());
        if (elegida == null) return;
        personalizarColor(elegida);
        try {
            biciActual.instalarHorquilla(elegida);
            System.out.println("[OK] Horquilla instalada correctamente.");
        } catch (IncompatibilidadException e) {
            System.out.println("\n[ERROR DE COMPATIBILIDAD] " + e.getMessage());
        }
    }

    private static void seleccionarRuedas() {
        Rueda elegida = elegirDeLista("RUEDAS DISPONIBLES", catalogo.getRuedas());
        if (elegida == null) return;
        personalizarColor(elegida);
        try {
            biciActual.instalarRuedas(elegida);
            System.out.println("[OK] Ruedas instaladas correctamente.");
        } catch (IncompatibilidadException e) {
            System.out.println("\n[ERROR DE COMPATIBILIDAD] " + e.getMessage());
        }
    }

    private static void seleccionarFrenos() {
        Freno elegido = elegirDeLista("FRENOS DISPONIBLES", catalogo.getFrenos());
        if (elegido == null) return;
        biciActual.instalarFrenos(elegido);
        System.out.println("[OK] Frenos instalados correctamente.");
    }

    private static void seleccionarManubrio() {
        Manubrio elegido = elegirDeLista("MANUBRIOS DISPONIBLES", catalogo.getManubrios());
        if (elegido == null) return;
        personalizarColor(elegido);
        biciActual.instalarManubrio(elegido);
        System.out.println("[OK] Manubrio instalado correctamente.");
    }

    private static <T extends Componente> T elegirDeLista(String titulo, List<T> lista) {
        System.out.println("\n=== " + titulo + " ===");
        for (int i = 0; i < lista.size(); i++) {
            System.out.printf("%d. %s%n", (i + 1), lista.get(i).toString());
        }
        System.out.println("0. Cancelar y volver");

        int indice = leerEntero("Elige el número de pieza: ");
        if (indice == 0) return null;
        if (indice < 1 || indice > lista.size()) {
            System.out.println("[!] Número fuera de rango.");
            return null;
        }
        return lista.get(indice - 1);
    }

    private static void personalizarColor(Componente comp) {
        System.out.print("Color actual: [" + comp.getColor() + "]. ¿Deseas cambiarlo? (Enter para mantener o escribe nuevo color): ");
        String nuevoColor = scanner.nextLine().trim();
        if (!nuevoColor.isEmpty()) {
            comp.setColor(nuevoColor);
        }
    }

    private static void mostrarEstadoActual() {
        System.out.println("\n================ FICHA TÉCNICA ACTUAL ================");
        List<Componente> instalados = biciActual.getComponentesInstalados();
        if (instalados.isEmpty()) {
            System.out.println("Aún no has agregado ninguna pieza a tu bicicleta.");
        } else {
            for (Componente c : instalados) {
                System.out.println(" * " + c.toString());
            }
        }
        System.out.println("------------------------------------------------------");
        System.out.printf("Peso Total: %.2f kg | Presupuesto: $%.2f USD%n",
                biciActual.calcularPesoTotalKg(), biciActual.calcularPrecioTotal());
        System.out.println("Estado: " + (biciActual.estaCompleta() ? "COMPLETA" : "INCOMPLETA (Faltan componentes)"));
        System.out.println("======================================================");
    }

    private static void exportarArchivo() {
        try {
            String ruta = Exportador.exportarCotizacion(biciActual);
            System.out.println("\n[OK] Cotización guardada exitosamente en la raíz del proyecto como: " + ruta);
        } catch (IOException e) {
            System.out.println("\n[ERROR] No se pudo guardar el archivo: " + e.getMessage());
        }
    }

    private static void reiniciarProyecto() {
        System.out.print("Nombre del nuevo proyecto: ");
        String nombre = scanner.nextLine().trim();
        if (nombre.isEmpty()) nombre = "Nuevo Proyecto";
        biciActual = new Bicicleta(nombre);
        System.out.println("[OK] Proyecto reiniciado.");
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[!] Por favor, ingresa solo números enteros.");
            }
        }
    }
}