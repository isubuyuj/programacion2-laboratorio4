package ejercicio1_animales;

/**
 * Clase Gato que implementa el método hacerSonido().
 */
public class Gato extends Animal {
    public Gato(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: ¡Miau miau!");
    }
}
