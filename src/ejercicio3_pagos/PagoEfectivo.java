package ejercicio3_pagos;

/**
 * Pago en efectivo que extiende Pago.
 */
public class PagoEfectivo extends Pago {
    public PagoEfectivo(double monto) {
        super(monto);
    }

    @Override
    public void procesarPago() {
        System.out.println("Procesando pago en efectivo por Q" + getMonto());
    }
}
