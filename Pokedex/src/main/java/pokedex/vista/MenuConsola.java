package pokedex.vista;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import pokedex.datos.EntrenadorDAO;
import pokedex.datos.FicheroEquipo;
import pokedex.datos.PokemonDAO;
import pokedex.modelo.Combate;
import pokedex.modelo.DatoInvalidoException;
import pokedex.modelo.Entrenador;
import pokedex.modelo.EquipoLlenoException;
import pokedex.modelo.Pokemon;
import pokedex.modelo.PokemonLegendario;
import pokedex.modelo.Tipo;

/**
 * Versión de consola de la Pokédex.
 *
 * @author Roberto Fernández Sánchez
 */
public class MenuConsola {

    private Scanner sc;
    private EntrenadorDAO entrenadorDAO = new EntrenadorDAO();
    private PokemonDAO pokemonDAO = new PokemonDAO();

    // Se recibe el Scanner del main: si hubiera dos Scanner leyendo del teclado se perderían datos
    public MenuConsola(Scanner sc) {
        this.sc = sc;
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println();
            System.out.println("===== POKÉDEX =====");
            System.out.println("1. Nuevo entrenador");
            System.out.println("2. Ver entrenadores y equipos");
            System.out.println("3. Capturar un Pokémon");
            System.out.println("4. Subir de nivel a un Pokémon");
            System.out.println("5. Liberar un Pokémon");
            System.out.println("6. Combate entre dos entrenadores");
            System.out.println("7. Guardar un equipo en un fichero de texto");
            System.out.println("8. Borrar un entrenador");
            System.out.println("0. Salir");
            opcion = leerEntero("Elige una opción: ");
            // Todas las opciones usan la base de datos, así que los errores de MySQL se tratan aquí una sola vez
            try {
                switch (opcion) {
                    case 1: nuevoEntrenador(); break;
                    case 2: verEntrenadores(); break;
                    case 3: capturar(); break;
                    case 4: subirNivel(); break;
                    case 5: liberar(); break;
                    case 6: combate(); break;
                    case 7: guardarFichero(); break;
                    case 8: borrarEntrenador(); break;
                    case 0: System.out.println("¡Hasta pronto!"); break;
                    default: System.out.println("Opción no válida");
                }
            } catch (SQLException e) {
                System.out.println("Error con la base de datos: " + e.getMessage());
                System.out.println("Comprueba que MySQL está arrancado y que has ejecutado sql/pokedex.sql");
            }
        } while (opcion != 0);
    }

    private void nuevoEntrenador() throws SQLException {
        String nombre = leerTexto("Nombre del entrenador: ");
        try {
            Entrenador e = new Entrenador(nombre);
            entrenadorDAO.insertar(e);
            System.out.println("Entrenador " + e.getNombre() + " creado");
        } catch (DatoInvalidoException e) {
            System.out.println(e.getMessage());
        }
    }

    private void verEntrenadores() throws SQLException {
        ArrayList<Entrenador> entrenadores = entrenadorDAO.listar();
        if (entrenadores.isEmpty()) {
            System.out.println("Todavía no hay entrenadores");
            return;
        }
        for (Entrenador e : entrenadores) {
            System.out.println(e + "  nivel medio " + Math.round(e.nivelMedio() * 10) / 10.0);
            for (Pokemon p : e.getEquipo()) {
                System.out.println("    " + p);
            }
        }
    }

    private void capturar() throws SQLException {
        Entrenador e = elegirEntrenador("¿Qué entrenador captura?");
        if (e == null) {
            return;
        }
        if (e.equipoLleno()) {
            System.out.println(e.getNombre() + " ya tiene el equipo lleno. Libera uno antes.");
            return;
        }
        String nombre = leerTexto("Nombre del Pokémon: ");
        int numero = leerEntero("Número de la Pokédex (1-" + Pokemon.NUMERO_MAXIMO + "): ");
        Tipo tipo = elegirTipo();
        int nivel = leerEntero("Nivel (1-" + Pokemon.NIVEL_MAXIMO + "): ");
        String resp = leerTexto("¿Es legendario? (s/n): ");
        try {
            Pokemon p;
            if (resp.equalsIgnoreCase("s")) {
                p = new PokemonLegendario(numero, nombre, tipo, nivel);
            } else {
                p = new Pokemon(numero, nombre, tipo, nivel);
            }
            e.capturar(p);
            pokemonDAO.insertar(p, e.getId());
            System.out.println("¡" + p.getNombre() + " capturado!");
        } catch (DatoInvalidoException ex) {
            System.out.println("No se ha podido capturar: " + ex.getMessage());
        } catch (EquipoLlenoException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void subirNivel() throws SQLException {
        Entrenador e = elegirEntrenador("¿De qué entrenador?");
        Pokemon p = elegirPokemon(e);
        if (p == null) {
            return;
        }
        try {
            p.subirNivel();
            pokemonDAO.actualizarNivel(p);
            System.out.println(p.getNombre() + " sube al nivel " + p.getNivel());
        } catch (DatoInvalidoException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void liberar() throws SQLException {
        Entrenador e = elegirEntrenador("¿De qué entrenador?");
        Pokemon p = elegirPokemon(e);
        if (p == null) {
            return;
        }
        String resp = leerTexto("¿Seguro que quieres liberar a " + p.getNombre() + "? (s/n): ");
        if (resp.equalsIgnoreCase("s")) {
            pokemonDAO.borrar(p);
            e.liberar(p);
            System.out.println(p.getNombre() + " vuelve a la naturaleza");
        }
    }

    private void combate() throws SQLException {
        Entrenador e1 = elegirEntrenador("Primer entrenador:");
        Pokemon p1 = elegirPokemon(e1);
        if (p1 == null) {
            return;
        }
        Entrenador e2 = elegirEntrenador("Segundo entrenador:");
        if (e2 != null && e2.getId() == e1.getId()) {
            System.out.println("Un entrenador no puede combatir contra sí mismo");
            return;
        }
        Pokemon p2 = elegirPokemon(e2);
        if (p2 == null) {
            return;
        }
        Combate combate = new Combate(p1, p2);
        Pokemon ganador = combate.luchar();
        System.out.println(p1.getNombre() + " ataca con " + combate.getAtaque1() + " de poder");
        System.out.println(p2.getNombre() + " ataca con " + combate.getAtaque2() + " de poder");
        System.out.println("¡Gana " + ganador.getNombre() + "!");
        try {
            ganador.subirNivel();
            pokemonDAO.actualizarNivel(ganador);
            System.out.println(ganador.getNombre() + " sube al nivel " + ganador.getNivel());
        } catch (DatoInvalidoException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void guardarFichero() throws SQLException {
        Entrenador e = elegirEntrenador("¿Qué equipo quieres guardar?");
        if (e == null) {
            return;
        }
        try {
            String fichero = FicheroEquipo.guardar(e);
            System.out.println("Equipo guardado en " + fichero);
        } catch (IOException ex) {
            System.out.println("No se ha podido escribir el fichero: " + ex.getMessage());
        }
    }

    private void borrarEntrenador() throws SQLException {
        Entrenador e = elegirEntrenador("¿Qué entrenador quieres borrar?");
        if (e == null) {
            return;
        }
        String resp = leerTexto("Se borrarán también sus " + e.getEquipo().size() + " Pokémon. ¿Seguro? (s/n): ");
        if (resp.equalsIgnoreCase("s")) {
            entrenadorDAO.borrar(e);
            System.out.println("Entrenador borrado");
        }
    }

    // ---------- Métodos de ayuda para pedir datos ----------

    /** Muestra los entrenadores numerados y devuelve el elegido, o null si no hay o se cancela. */
    private Entrenador elegirEntrenador(String pregunta) throws SQLException {
        ArrayList<Entrenador> entrenadores = entrenadorDAO.listar();
        if (entrenadores.isEmpty()) {
            System.out.println("Todavía no hay entrenadores. Crea uno con la opción 1.");
            return null;
        }
        System.out.println(pregunta);
        for (int i = 0; i < entrenadores.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + entrenadores.get(i));
        }
        int n = leerEntero("Número (0 para cancelar): ");
        if (n < 1 || n > entrenadores.size()) {
            return null;
        }
        return entrenadores.get(n - 1);
    }

    private Pokemon elegirPokemon(Entrenador e) {
        if (e == null) {
            return null;
        }
        ArrayList<Pokemon> equipo = e.getEquipo();
        if (equipo.isEmpty()) {
            System.out.println(e.getNombre() + " no tiene ningún Pokémon");
            return null;
        }
        for (int i = 0; i < equipo.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + equipo.get(i));
        }
        int n = leerEntero("Número del Pokémon (0 para cancelar): ");
        if (n < 1 || n > equipo.size()) {
            return null;
        }
        return equipo.get(n - 1);
    }

    private Tipo elegirTipo() {
        Tipo[] tipos = Tipo.values();
        for (int i = 0; i < tipos.length; i++) {
            System.out.print((i + 1) + ". " + tipos[i] + "  ");
        }
        System.out.println();
        int n;
        do {
            n = leerEntero("Tipo: ");
        } while (n < 1 || n > tipos.length);
        return tipos[n - 1];
    }

    private int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (true) {
            try {
                int n = sc.nextInt();
                sc.nextLine();
                return n;
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.print("Eso no es un número. Prueba otra vez: ");
            }
        }
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }
}
