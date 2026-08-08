package ejercicio3_pagos;

/**
 * Ejercicio 3: Sistema de Pagos.
 * Clase base que define un pago genérico.
 */
public class Pago {
    private double monto;

    public Pago(double monto) {
        this.monto = monto;
    }

    public double getMonto() {
        return monto;
    }

    /**
     * Procesar un pago genérico.
     */
    public void procesarPago() {
        System.out.println("Procesando pago de Q" + monto);
    }
}
