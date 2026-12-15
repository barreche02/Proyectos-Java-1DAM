package pokedex.datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Datos para conectarse a MySQL y un método para cerrarlo todo al terminar.
 * El usuario y la base de datos se crean con el script sql/pokedex.sql.
 *
 * @author Roberto Fernández Sánchez
 */
public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/pokedex";
    // Usuario de prueba que solo tiene permisos sobre la base de datos pokedex
    private static final String USUARIO = "pokedex_app";
    private static final String PASSWORD = "Pokedex_Prueba_2026";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }

    /** Cierra lo que esté abierto. Se puede pasar null en lo que no se haya usado. */
    public static void cerrar(ResultSet rs, PreparedStatement ps, Connection conexion) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (conexion != null) {
                conexion.close();
            }
        } catch (SQLException e) {
            System.out.println("No se pudo cerrar la conexión con la base de datos: " + e.getMessage());
        }
    }
}
