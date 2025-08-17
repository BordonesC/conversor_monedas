package com.conversor.util;

public class Menu {
    private final String[] opciones = {
            "Peso Chileno (CLP) → Dólar (USD)",
            "Peso Chileno (CLP) → Real Brasileño (BRL)",
            "Peso Chileno (CLP) → Peso Argentino (ARS)",
            "Peso Chileno (CLP) → Euro (EUR)"
    };

    public void mostrarOpciones() {
        System.out.println("\nSeleccione una opción de conversión:");
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    public String getMonedaDestino(int opcion) {
        switch (opcion) {
            case 1:
                return "USD";
            case 2:
                return "BRL";
            case 3:
                return "ARS";
            case 4:
                return "EUR";
            default:
                return null;
        }
    }
}