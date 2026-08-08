package ejercicio1_animales;

/**
 * Ejercicio 1: Sistema de Animales.
 * Clase abstracta que define el nombre común y el método hacerSonido.
 */
public abstract class Animal {
    private String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * Método que obliga a cada animal a definir su sonido.
     */
    public abstract void hacerSonido();
}
