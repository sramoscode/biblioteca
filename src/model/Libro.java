package model;

/**
 * Libro
 */
public class Libro {
    // Atributos
    private String titulo;
    private String autor;
    private boolean disponible;

    // Getters

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public boolean isDisponible() {
        return disponible;
    }

    // Setters

    public void setTitulo(String titulo) { // no son necesarios pero como es para prácticar...
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    // Const

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }

    // Metodos

    public void verInfo() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Disponibilidad: " + (disponible ? "disponible" : "no disponible"));
    }

    public void prestarLibro() {
        if (!disponible) {
            System.out.println("Libro no disponible");
        } else {
            disponible = false;
            System.out.println("Se ha prestado el libro: " + titulo);
        }
    }

    public void devolverLibro() {
        if (disponible) {
            System.out.println("Libro no cogido, no hace falta devolver");
        } else {
            disponible = true;
            System.out.println("Se ha devuelto el libro: " + titulo);
        }
    }
}

// === Biblioteca ===

// 1. Ver libro
// 2. Prestar libro
// 3. Devolver libro
// 4. Salir