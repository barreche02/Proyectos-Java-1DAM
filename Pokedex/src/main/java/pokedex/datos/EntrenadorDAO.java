package pokedex.datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import pokedex.modelo.DatoInvalidoException;
import pokedex.modelo.Entrenador;
import pokedex.modelo.EquipoLlenoException;
import pokedex.modelo.Pokemon;

/**
 * Guarda, borra y lee entrenadores de la tabla entrenador.
 *
 * @author Roberto Fernández Sánchez
 */
public class EntrenadorDAO {

    private PokemonDAO pokemonDAO = new PokemonDAO();

    /** Guarda un entrenador nuevo. Lanza DatoInvalidoException si ya existe uno con ese nombre. */
    public void insertar(Entrenador entrenador) throws SQLException, DatoInvalidoException {
        if (existe(entrenador.getNombre())) {
            throw new DatoInvalidoException("Ya hay un entrenador que se llama " + entrenador.getNombre());
        }
        Connection conexion = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conexion = Conexion.conectar();
            ps = conexion.prepareStatement("INSERT INTO entrenador (nombre) VALUES (?)");
            ps.setString(1, entrenador.getNombre());
            ps.executeUpdate();
            ps.close();
            ps = conexion.prepareStatement("SELECT id FROM entrenador WHERE nombre = ?");
            ps.setString(1, entrenador.getNombre());
            rs = ps.executeQuery();
            if (rs.next()) {
                entrenador.setId(rs.getInt("id"));
            }
        } finally {
            Conexion.cerrar(rs, ps, conexion);
        }
    }

    public boolean existe(String nombre) throws SQLException {
        Connection conexion = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conexion = Conexion.conectar();
            ps = conexion.prepareStatement("SELECT id FROM entrenador WHERE nombre = ?");
            ps.setString(1, nombre.trim());
            rs = ps.executeQuery();
            return rs.next();
        } finally {
            Conexion.cerrar(rs, ps, conexion);
        }
    }

    /** Borra un entrenador. Sus Pokémon se borran solos por el ON DELETE CASCADE de la tabla. */
    public void borrar(Entrenador entrenador) throws SQLException {
        Connection conexion = null;
        PreparedStatement ps = null;
        try {
            conexion = Conexion.conectar();
            ps = conexion.prepareStatement("DELETE FROM entrenador WHERE id = ?");
            ps.setInt(1, entrenador.getId());
            ps.executeUpdate();
        } finally {
            Conexion.cerrar(null, ps, conexion);
        }
    }

    /** Devuelve todos los entrenadores ordenados por nombre, cada uno con su equipo. */
    public ArrayList<Entrenador> listar() throws SQLException {
        ArrayList<Entrenador> lista = new ArrayList<>();
        Connection conexion = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conexion = Conexion.conectar();
            ps = conexion.prepareStatement("SELECT * FROM entrenador ORDER BY nombre");
            rs = ps.executeQuery();
            while (rs.next()) {
                try {
                    Entrenador e = new Entrenador(rs.getString("nombre"));
                    e.setId(rs.getInt("id"));
                    lista.add(e);
                } catch (DatoInvalidoException ex) {
                    System.out.println("Se ignora un entrenador mal guardado: " + ex.getMessage());
                }
            }
        } finally {
            Conexion.cerrar(rs, ps, conexion);
        }
        // Cargamos el equipo de cada uno
        for (Entrenador e : lista) {
            for (Pokemon p : pokemonDAO.listarDe(e.getId())) {
                try {
                    e.capturar(p);
                } catch (EquipoLlenoException ex) {
                    System.out.println("Aviso: " + ex.getMessage() + ". No se carga " + p.getNombre());
                }
            }
        }
        return lista;
    }
}
