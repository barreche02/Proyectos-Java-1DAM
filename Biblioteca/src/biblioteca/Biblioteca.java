package biblioteca;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Biblioteca {

    public static void main(String[] args) {
        Libro l1 = new Libro("Don Quijote de la Mancha", 1);
        Libro l2 = new Libro("La Celestina", 2);
        Biblio b = new Biblio("Biblioteca municipal");
        b.meterLibro(l1);
        b.meterLibro(l2);
        System.out.println(b);
    }
    
}
