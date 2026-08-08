package ejercicio2_vehiculos;

/**
 * Clase Moto que extiende Vehiculo y añade información sobre si tiene sidecar.
 */
public class Moto extends Vehiculo {
    private boolean tieneSidecar;

    public Moto(String marca, String modelo, int anio, boolean tieneSidecar) {
        super(marca, modelo, anio);
        this.tieneSidecar = tieneSidecar;
    }

    public boolean tieneSidecar() {
        return tieneSidecar;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Moto -> Marca: " + getMarca() + ", Modelo: " + getModelo() + ", Año: " + getAnio() + ", Sidecar: " + (tieneSidecar ? "Sí" : "No"));
    }
}
