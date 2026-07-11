import model.Libro;

/**
 * Main
 */
public class Main {

    public static void main(String[] args) {
        Libro libro1 = new Libro("Comunicacion no verbal", "Flora Davis");
        libro1.verInfo();
        libro1.devolverLibro();
        libro1.verInfo();
        libro1.prestarLibro();
        libro1.verInfo();
        libro1.devolverLibro();
    }
}