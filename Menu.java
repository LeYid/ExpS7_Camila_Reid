

package Exp_S6_Camila_Reid;

import java.util.Scanner;
import Exp_S6_Camila_Reid.modelo.Entrada;
import Exp_S6_Camila_Reid.servicio.GestorEntradas;

public class Menu {

    private final GestorEntradas gestor = new GestorEntradas();
    private final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        new Menu().iniciar();
    }

    public void iniciar() {
        int opcion = -1;

        do {
            System.out.println("\n=== MENÚ TEATRO MORO ===");
            System.out.println("1. Comprar entrada");
            System.out.println("2. Ver resumen de ventas");
            System.out.println("3. Mostrar ingresos totales");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            if (!sc.hasNextInt()) {
                System.out.println("Error: Debes ingresar un número válido.");
                sc.next();
                continue;
            }

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> comprarEntrada();
                case 2 -> mostrarResumen();
                case 3 -> System.out.println("Ingresos totales: $" + gestor.getIngresosTotales());
                case 0 -> System.out.println("Gracias por su compra. ¡Hasta luego!");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void comprarEntrada() {
        System.out.print("Ingresa ubicación (VIP/Platea/General): ");
        String ubicacion = sc.nextLine();
        double precioBase = Teatro.getPrecio(ubicacion);
        if (precioBase == 0) {
            System.out.println("Ubicación inválida.");
            return;
        }

        System.out.print("Ingresa fila (A-C): ");
        String filaStr = sc.nextLine();
        if (!filaStr.matches("[ABCabc]")) {
            System.out.println("Fila inválida.");
            return;
        }
        char fila = Character.toUpperCase(filaStr.charAt(0));

        System.out.print("Ingresa número de asiento (1-6): ");
        if (!sc.hasNextInt()) {
            System.out.println("Número inválido.");
            sc.nextLine();
            return;
        }
        int numAsiento = sc.nextInt();
        sc.nextLine();
        if (numAsiento < 1 || numAsiento > 6) {
            System.out.println("Asiento inválido.");
            return;
        }

        if (gestor.asientoOcupado(fila, numAsiento)) {
            System.out.println("Ese asiento ya está ocupado.");
            return;
        }

        System.out.print("¿Es estudiante? (s/n): ");
        boolean esEstudiante = sc.nextLine().equalsIgnoreCase("s");

        System.out.print("¿Es tercera edad? (s/n): ");
        boolean esTerceraEdad = sc.nextLine().equalsIgnoreCase("s");

        String tipoCliente = esEstudiante ? "Estudiante" : esTerceraEdad ? "Tercera Edad" : "Normal";
        double descuento = esEstudiante ? 0.10 : esTerceraEdad ? 0.15 : 0;
        double precioFinal = precioBase * (1 - descuento);

        int numeroEntrada = gestor.generarNumero();
        Entrada entrada = new Entrada(numeroEntrada, ubicacion, fila, numAsiento, tipoCliente, precioFinal);
        gestor.venderEntrada(entrada);

        System.out.println("\n[DEBUG] Nº Entrada: " + numeroEntrada + ", Asiento: " + fila + numAsiento + ", Precio final: $" + precioFinal);
        System.out.println(entrada);
    }

    private void mostrarResumen() {
        System.out.println("\n=== RESUMEN DE VENTAS ===");
        if (gestor.getEntradasVendidas().isEmpty()) {
            System.out.println("No se han vendido entradas.");
            return;
        }
        for (Entrada e : gestor.getEntradasVendidas()) {
            System.out.println(e);
        }
        System.out.println("Ingresos totales: $" + gestor.getIngresosTotales());
    }
}
