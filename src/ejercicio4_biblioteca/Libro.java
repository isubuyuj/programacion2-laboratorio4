package ejercicio4_biblioteca;

/**
 * Clase Libro que extiende Material y añade la cantidad de páginas.
 */
public class Libro extends Material {
    private int paginas;

    public Libro(String titulo, String autor, int paginas) {
        super(titulo, autor);
        this.paginas = paginas;
    }

    public int getPaginas() {
        return paginas;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Libro -> Título: " + getTitulo() + ", Autor: " + getAutor() + ", Páginas: " + paginas);
    }
}
