package pokedex.modelo;

/**
 * Tipos de Pokémon. Un enum es una lista cerrada de valores: un Pokémon
 * solo puede ser de uno de estos tipos y no de cualquier texto.
 *
 * @author Roberto Fernández Sánchez
 */
public enum Tipo {
    FUEGO, AGUA, PLANTA, ELECTRICO, TIERRA, NORMAL;

    /**
     * Cuánto daño hace un ataque de este tipo contra un rival.
     * 2 = muy eficaz, 0.5 = poco eficaz, 0 = no le afecta, 1 = normal.
     */
    public double eficaciaContra(Tipo rival) {
        switch (this) {
            case FUEGO:
                if (rival == PLANTA) return 2;
                if (rival == AGUA || rival == FUEGO) return 0.5;
                break;
            case AGUA:
                if (rival == FUEGO || rival == TIERRA) return 2;
                if (rival == PLANTA || rival == AGUA) return 0.5;
                break;
            case PLANTA:
                if (rival == AGUA || rival == TIERRA) return 2;
                if (rival == FUEGO || rival == PLANTA) return 0.5;
                break;
            case ELECTRICO:
                if (rival == AGUA) return 2;
                if (rival == TIERRA) return 0;
                if (rival == PLANTA || rival == ELECTRICO) return 0.5;
                break;
            case TIERRA:
                if (rival == FUEGO || rival == ELECTRICO) return 2;
                if (rival == PLANTA) return 0.5;
                break;
            case NORMAL:
                break;
        }
        return 1;
    }

    /** Nombre para mostrar: "Eléctrico" en vez de "ELECTRICO". */
    @Override
    public String toString() {
        if (this == ELECTRICO) {
            return "Eléctrico";
        }
        String nombre = name().toLowerCase();
        return nombre.substring(0, 1).toUpperCase() + nombre.substring(1);
    }
}
