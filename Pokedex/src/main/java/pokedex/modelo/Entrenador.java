package pokedex.modelo;

import java.util.ArrayList;

/**
 * Un entrenador con su equipo de hasta 6 Pokémon.
 *
 * @author Roberto Fernández Sánchez
 */
public class Entrenador {

    public static final int MAXIMO_EQUIPO = 6;

    private int id;
    private String nombre;
    private ArrayList<Pokemon> equipo;

    public Entrenador(String nombre) throws DatoInvalidoException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoInvalidoException("El nombre del entrenador no puede estar vacío");
        }
        if (nombre.trim().length() > 30) {
            throw new DatoInvalidoException("El nombre no puede tener más de 30 letras");
        }
        this.nombre = nombre.trim();
        this.equipo = new ArrayList<>();
    }

    public void capturar(Pokemon pokemon) throws EquipoLlenoException {
        if (equipo.size() >= MAXIMO_EQUIPO) {
            throw new EquipoLlenoException(nombre + " ya tiene " + MAXIMO_EQUIPO + " Pokémon en el equipo");
        }
        equipo.add(pokemon);
    }

    public void liberar(Pokemon pokemon) {
        equipo.remove(pokemon);
    }

    /** Busca un Pokémon del equipo por su nombre, sin importar mayúsculas. Devuelve null si no está. */
    public Pokemon buscar(String nombre) {
        for (Pokemon p : equipo) {
            if (p.getNombre().equalsIgnoreCase(nombre.trim())) {
                return p;
            }
        }
        return null;
    }

    public double nivelMedio() {
        if (equipo.isEmpty()) {
            return 0;
        }
        int suma = 0;
        for (Pokemon p : equipo) {
            suma += p.getNivel();
        }
        return (double) suma / equipo.size();
    }

    public boolean equipoLleno() {
        return equipo.size() >= MAXIMO_EQUIPO;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Pokemon> getEquipo() {
        return equipo;
    }

    @Override
    public String toString() {
        return nombre + " (" + equipo.size() + "/" + MAXIMO_EQUIPO + ")";
    }
}
