package ejercicio2_vehiculos;

/**
 * Clase Carro que extiende Vehiculo y añade número de puertas.
 */
public class Carro extends Vehiculo {
    private int puertas;

    public Carro(String marca, String modelo, int anio, int puertas) {
        super(marca, modelo, anio);
        this.puertas = puertas;
    }

    public int getPuertas() {
        return puertas;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Carro -> Marca: " + getMarca() + ", Modelo: " + getModelo() + ", Año: " + getAnio() + ", Puertas: " + puertas);
    }
}
