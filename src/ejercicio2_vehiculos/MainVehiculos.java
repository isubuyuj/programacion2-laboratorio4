package ejercicio2_vehiculos;

/**
 * Main para el Ejercicio 2: demuestra el sistema de vehículos.
 */
public class MainVehiculos {
    public static void main(String[] args) {
        System.out.println("=== Ejercicio 2: Sistema de Vehículos ===");

        Vehiculo carro = new Carro("Toyota", "Corolla", 2022, 4);
        Vehiculo moto = new Moto("Honda", "CBR", 2021, false);

        carro.mostrarDatos();
        moto.mostrarDatos();
    }
}
