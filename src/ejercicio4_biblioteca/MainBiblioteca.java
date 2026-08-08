package ejercicio4_biblioteca;

/**
 * Main para el Ejercicio 4: demuestra el sistema de biblioteca.
 */
public class MainBiblioteca {
    public static void main(String[] args) {
        System.out.println("=== Ejercicio 4: Sistema de Biblioteca ===");

        Material libro = new Libro("El Principito", "Antoine de Saint-Exupéry", 96);
        Material revista = new Revista("National Geographic", "Varios", 120);

        libro.mostrarInformacion();
        revista.mostrarInformacion();
    }
}
