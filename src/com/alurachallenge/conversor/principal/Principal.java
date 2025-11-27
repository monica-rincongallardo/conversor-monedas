package com.alurachallenge.conversor.principal;

import com.alurachallenge.conversor.modelos.Moneda;
import com.alurachallenge.conversor.modelos.RegistroConversion;
import com.alurachallenge.conversor.servicios.ConsultaMoneda;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Principal {
    // método auxiliar para mostrar el historial en la opción 7
    private static void mostrarHistorial(List<RegistroConversion> historial) {
        if (historial.isEmpty()) {
            System.out.println("\n--- El historial está vació. Realice una converión primero. ---\n");
            return;
        }
        System.out.println("\n--- Historial de Conversiones ---");
        for (RegistroConversion registro : historial) {
            System.out.println(registro);
        }
        System.out.println("-------------------------------------------\n");
    }

    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        ConsultaMoneda consulta = new ConsultaMoneda();
        List<RegistroConversion> historialConversiones = new ArrayList<>();

        // cargar las tasas al inicio (base: USD)
        Moneda monedasDisponibles;
        try {
            System.out.println("Cargando tasas de conversiones (Base USD)...");
            monedasDisponibles = consulta.buscaMoneda();
            System.out.println("Tasas cargadas exitosamente. El conversor está listo.");
        } catch (RuntimeException e) {
            System.out.println("\n--- Error fatal al iniciar la aplicación: " + e.getMessage());
            System.out.println("Por favor, revise su conexión");
            return;
        }

        Map<String, Double> tasas = monedasDisponibles.conversion_rates();
        int opcion = 0;

        while (opcion != 8){
            System.out.println("**********************************************");
            System.out.println("Sea bienvenido/a al Conversor de Moneda");
            System.out.println("\n1) Dólar --> Peso argentino");
            System.out.println("2) Peso argentino --> Dólar");
            System.out.println("2) Peso argentino --> Dólar");
            System.out.println("3) Dólar --> Real brasileño");
            System.out.println("4) Real brasileño --> Dólar");
            System.out.println("5) Dólar --> Peso colombiano");
            System.out.println("6) Peso colombiano --> Dólar");
            System.out.println("7) Ver Hisotial de Conversiones");
            System.out.println("8) Salir");
            System.out.println("Elija una opción válida");
            System.out.println("**********************************************");

            try {
                opcion = Integer.valueOf(lectura.nextLine());

                if (opcion == 8) {
                    System.out.println("Finalizanco el programa. ¡Gracias por usar nuestros servicios");
                    break;
                }

                if (opcion == 7) {
                    mostrarHistorial(historialConversiones);
                    continue;
                }

                if (opcion < 1 || opcion > 8) {
                    System.out.println("Opción no válida, por favor intente de nueve.");
                    continue;
                }

                // variables para la lógica y el registro del historial
                String baseCode = "";
                String targetCode = "";
                double tasaConversion = 0;

                switch (opcion) {
                    case 1: // USD --> ARS (tasa directa)
                        baseCode = "USD";
                        targetCode = "ARS";
                        tasaConversion = tasas.get("ARS");
                        break;
                    case 2: // ARS --> USD (tasa inversa: 1 / tasa ARS)
                        baseCode = "ARS";
                        targetCode = "USD";
                        tasaConversion = 1 / tasas.get("ARS");
                        break;
                    case 3: // USD --> BRL (tasa directa)
                        baseCode = "USD";
                        targetCode = "BRL";
                        tasaConversion = tasas.get("BRL");
                        break;
                    case 4: // BRL --> USD (tasa inversa: 1 / tasa BRL)
                        baseCode = "BRL";
                        targetCode = "USD";
                        tasaConversion = 1 / tasas.get("BRL");
                        break;
                    case 5: // USD --> COP (tasa directa)
                        baseCode = "USD";
                        targetCode = "COP";
                        tasaConversion = tasas.get("COP");
                        break;
                    case 6: // COP --> USD (tasa inversa: 1 / tasa COP)
                        baseCode = "COP";
                        targetCode = "USD";
                        tasaConversion = 1 / tasas.get("COP");
                        break;
                }

                System.out.println("Ingrese el valor que desea convertir:");
                double valorAConvertir = Double.parseDouble(lectura.nextLine());

                // cálculo y visualización
                double resultado = valorAConvertir * tasaConversion;
                System.out.printf("El valor %.2f [%s] corresponde al valor final de =>>> %.2f [%s]%n",
                        valorAConvertir, baseCode, resultado, targetCode);

                // registro de la conversión con marca de tiempo
                RegistroConversion nuevoRegistro = new RegistroConversion(
                        baseCode,
                        targetCode,
                        valorAConvertir,
                        resultado);
                historialConversiones.add(nuevoRegistro);

                System.out.println("Conversión resgitrada en el historial.\n");
            } catch (NumberFormatException e){
                System.out.println("Error: Por favor ingrese un número válido.");
            } catch (NullPointerException e) {
                System.out.println("Error: la tasa de conversión para esa moneda no pudo ser encontrada");
            } catch (RuntimeException e) {
                System.out.println("Ocurrión un error inesperado. Mensaje: " + e.getMessage());
            }
        }

    }
}
