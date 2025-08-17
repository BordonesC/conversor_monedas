package com.conversor;

import com.conversor.service.ExchangeRateService;
import com.conversor.util.Menu;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExchangeRateService service = new ExchangeRateService();
        Menu menu = new Menu();

        System.out.println("==================================");
        System.out.println("--- Bienvenido al Conversor CLP ---");
        System.out.println("==================================");

        if (!service.apiKeyDisponible()) {
            System.out.println("No se encontró la API Key. Por favor, valida la configuración");
            return;
        }

        boolean continuar = true;
        while (continuar) {
            try {
                menu.mostrarOpciones();
                int opcion = obtenerEntero(sc, 0, 4);

                if (opcion == 0) {
                    System.out.println("Gracias por usar el conversor. Adiós!");
                    break;
                }

                System.out.print("Ingrese monto en Pesos Chilenos (CLP): ");
                double monto = obtenerDoublePositivo(sc);

                String monedaDestino = menu.getMonedaDestino(opcion);
                if (monedaDestino == null) {
                    System.out.println("Opción no válida");
                    continue;
                }

                double resultado = service.convertir("CLP", monedaDestino, monto);
                if (resultado != -1) {
                    System.out.printf("%.2f CLP = %.2f %s%n%n", monto, resultado, monedaDestino);
                } else {
                    System.out.println("Error al obtener la tasa de conversión.%n");
                }

                System.out.println("Qué desea hacer ahora?");
                System.out.println("1. Volver al menú principal");
                System.out.println("2. Salir");
                System.out.print("Opción: ");
                int siguiente = obtenerEntero(sc, 1, 2);

                if (siguiente == 2) {
                    System.out.println("Gracias por usar el conversor. Adiós!");
                    continuar = false;
                }

            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
                sc.nextLine();
            }
        }
        sc.close();
    }

    private static int obtenerEntero(Scanner sc, int min, int max) {
        while (true) {
            try {
                int valor = sc.nextInt();
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.printf("Por favor ingrese un número entre %d y %d: ", min, max);
            } catch (InputMismatchException e) {
                System.out.print("Entrada no válida. Por favor ingrese un número: ");
                sc.nextLine();
            }
        }
    }

    private static double obtenerDoublePositivo(Scanner sc) {
        while (true) {
            try {
                double valor = sc.nextDouble();
                if (valor > 0) {
                    return valor;
                }
                System.out.print("El monto debe ser positivo. Intente nuevamente: ");
            } catch (InputMismatchException e) {
                System.out.print("Entrada no válida. Por favor ingrese un número: ");
                sc.nextLine();
            }
        }
    }
}