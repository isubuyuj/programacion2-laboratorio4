package ejercicio2_vehiculos;

/**
 * Ejercicio 2: Sistema de Vehículos.
 * Clase base que define atributos comunes de un vehículo.
 */
public class Vehiculo {
    private String marca;
    private String modelo;
    private int anio;

    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnio() {
        return anio;
    }

    /**
     * Muestra la información básica del vehículo.
     */
    public void mostrarDatos() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Año: " + anio);
    }
}
