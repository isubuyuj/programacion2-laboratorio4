package ejercicio3_pagos;

/**
 * Main para el Ejercicio 3: demuestra el sistema de pagos.
 */
public class MainPagos {
    public static void main(String[] args) {
        System.out.println("=== Ejercicio 3: Sistema de Pagos ===");

        Pago pagoTarjeta = new PagoTarjeta(450.00, "1234-5678-9012-3456");
        Pago pagoEfectivo = new PagoEfectivo(250.50);

        pagoTarjeta.procesarPago();
        pagoEfectivo.procesarPago();
    }
}
