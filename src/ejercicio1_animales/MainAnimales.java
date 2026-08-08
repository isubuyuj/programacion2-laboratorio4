package ejercicio1_animales;

/**
 * Main para el Ejercicio 1: demuestra el sistema de animales.
 */
public class MainAnimales {
    public static void main(String[] args) {
        System.out.println("=== Ejercicio 1: Sistema de Animales ===");

        Animal perro = new Perro("Rex");
        Animal gato = new Gato("Michi");

        perro.hacerSonido();
        gato.hacerSonido();
    }
}
