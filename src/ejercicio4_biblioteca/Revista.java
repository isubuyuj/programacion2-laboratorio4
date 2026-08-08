package ejercicio4_biblioteca;

/**
 * Clase Revista que extiende Material y añade el número de edición.
 */
public class Revista extends Material {
    private int numeroEdicion;

    public Revista(String titulo, String autor, int numeroEdicion) {
        super(titulo, autor);
        this.numeroEdicion = numeroEdicion;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Revista -> Título: " + getTitulo() + ", Autor: " + getAutor() + ", Edición: " + numeroEdicion);
    }
}
