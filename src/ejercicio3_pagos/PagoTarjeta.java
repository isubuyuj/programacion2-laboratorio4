package ejercicio3_pagos;

/**
 * Pago con tarjeta que extiende Pago.
 */
public class PagoTarjeta extends Pago {
    private String numeroTarjeta;

    public PagoTarjeta(double monto, String numeroTarjeta) {
        super(monto);
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    @Override
    public void procesarPago() {
        System.out.println("Procesando pago con tarjeta " + numeroTarjeta + " por Q" + getMonto());
    }
}
