package pokedex.datos;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import pokedex.modelo.Entrenador;
import pokedex.modelo.Pokemon;

/**
 * Guarda el equipo de un entrenador en un fichero de texto, por ejemplo
 * equipo_Roberto.txt, en la carpeta del proyecto.
 *
 * @author Roberto Fernández Sánchez
 */
public class FicheroEquipo {

    /** Escribe el fichero y devuelve su nombre. */
    public static String guardar(Entrenador entrenador) throws IOException {
        String nombreFichero = "equipo_" + entrenador.getNombre().replace(' ', '_') + ".txt";
        BufferedWriter bw = null;
        try {
            bw = new BufferedWriter(new FileWriter(nombreFichero));
            bw.write("Equipo de " + entrenador.getNombre());
            bw.newLine();
            bw.write("--------------------------------");
            bw.newLine();
            for (Pokemon p : entrenador.getEquipo()) {
                bw.write(p.toString());
                bw.newLine();
            }
            bw.write("--------------------------------");
            bw.newLine();
            bw.write("Pokémon: " + entrenador.getEquipo().size() + "   Nivel medio: "
                    + Math.round(entrenador.nivelMedio() * 10) / 10.0);
            bw.newLine();
        } finally {
            if (bw != null) {
                bw.close();
            }
        }
        return nombreFichero;
    }
}
