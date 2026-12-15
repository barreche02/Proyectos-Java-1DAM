package pokedex.datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import pokedex.modelo.DatoInvalidoException;
import pokedex.modelo.Pokemon;
import pokedex.modelo.PokemonLegendario;
import pokedex.modelo.Tipo;

/**
 * Guarda, cambia, borra y lee Pokémon de la tabla pokemon.
 * DAO significa "Data Access Object": la única clase que habla con esa tabla.
 *
 * @author Roberto Fernández Sánchez
 */
public class PokemonDAO {

    public void insertar(Pokemon pokemon, int entrenadorId) throws SQLException {
        Connection conexion = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conexion = Conexion.conectar();
            ps = conexion.prepareStatement(
                    "INSERT INTO pokemon (numero, nombre, tipo, nivel, legendario, entrenador_id) VALUES (?, ?, ?, ?, ?, ?)");
            ps.setInt(1, pokemon.getNumero());
            ps.setString(2, pokemon.getNombre());
            ps.setString(3, pokemon.getTipo().name());
            ps.setInt(4, pokemon.getNivel());
            ps.setBoolean(5, pokemon.isLegendario());
            ps.setInt(6, entrenadorId);
            ps.executeUpdate();
            ps.close();
            // Recuperamos el id que le ha dado MySQL al nuevo Pokémon
            ps = conexion.prepareStatement("SELECT MAX(id) FROM pokemon WHERE entrenador_id = ?");
            ps.setInt(1, entrenadorId);
            rs = ps.executeQuery();
            if (rs.next()) {
                pokemon.setId(rs.getInt(1));
            }
        } finally {
            Conexion.cerrar(rs, ps, conexion);
        }
    }

    public void actualizarNivel(Pokemon pokemon) throws SQLException {
        Connection conexion = null;
        PreparedStatement ps = null;
        try {
            conexion = Conexion.conectar();
            ps = conexion.prepareStatement("UPDATE pokemon SET nivel = ? WHERE id = ?");
            ps.setInt(1, pokemon.getNivel());
            ps.setInt(2, pokemon.getId());
            ps.executeUpdate();
        } finally {
            Conexion.cerrar(null, ps, conexion);
        }
    }

    public void borrar(Pokemon pokemon) throws SQLException {
        Connection conexion = null;
        PreparedStatement ps = null;
        try {
            conexion = Conexion.conectar();
            ps = conexion.prepareStatement("DELETE FROM pokemon WHERE id = ?");
            ps.setInt(1, pokemon.getId());
            ps.executeUpdate();
        } finally {
            Conexion.cerrar(null, ps, conexion);
        }
    }

    /** Devuelve los Pokémon de un entrenador, del más antiguo al más nuevo. */
    public ArrayList<Pokemon> listarDe(int entrenadorId) throws SQLException {
        ArrayList<Pokemon> lista = new ArrayList<>();
        Connection conexion = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conexion = Conexion.conectar();
            ps = conexion.prepareStatement("SELECT * FROM pokemon WHERE entrenador_id = ? ORDER BY id");
            ps.setInt(1, entrenadorId);
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(crearPokemon(rs));
            }
        } finally {
            Conexion.cerrar(rs, ps, conexion);
        }
        return lista;
    }

    /** Convierte la fila actual del ResultSet en un objeto Pokemon o PokemonLegendario. */
    private Pokemon crearPokemon(ResultSet rs) throws SQLException {
        int numero = rs.getInt("numero");
        String nombre = rs.getString("nombre");
        int nivel = rs.getInt("nivel");
        try {
            Tipo tipo = Tipo.valueOf(rs.getString("tipo"));
            Pokemon p;
            if (rs.getBoolean("legendario")) {
                p = new PokemonLegendario(numero, nombre, tipo, nivel);
            } else {
                p = new Pokemon(numero, nombre, tipo, nivel);
            }
            p.setId(rs.getInt("id"));
            return p;
        } catch (DatoInvalidoException e) {
            throw new SQLException("Hay un Pokémon mal guardado en la base de datos (" + nombre + "): " + e.getMessage());
        } catch (IllegalArgumentException e) {
            // Tipo.valueOf lanza esta excepción si el tipo guardado no existe en el enum
            throw new SQLException("El Pokémon " + nombre + " tiene un tipo que no existe: " + rs.getString("tipo"));
        }
    }
}
