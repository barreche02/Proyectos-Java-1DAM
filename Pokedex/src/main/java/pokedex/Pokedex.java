package pokedex;

import java.util.Scanner;
import pokedex.vista.MenuConsola;
import pokedex.vista.VentanaPokedex;

/**
 * Programa principal: pregunta si se quiere usar la consola o la ventana.
 *
 * @author Roberto Fernández Sánchez
 */
public class Pokedex {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bienvenido a la Pokédex");
        System.out.println("1. Usar la consola  2. Abrir la ventana");
        String resp = sc.nextLine().trim();
        if (resp.equals("2")) {
            new VentanaPokedex().setVisible(true);
        } else {
            new MenuConsola(sc).iniciar();
        }
    }
}
