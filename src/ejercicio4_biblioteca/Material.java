package ejercicio4_biblioteca;

/**
 * Ejercicio 4: Sistema de Biblioteca.
 * Clase base que define los atributos comunes de un material.
 */
public class Material {
    private String titulo;
    private String autor;

    public Material(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    /**
     * Muestra la información básica del material.
     */
    public void mostrarInformacion() {
        System.out.println("Título: " + titulo + ", Autor: " + autor);
    }
}
