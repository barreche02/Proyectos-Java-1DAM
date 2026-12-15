package pokedex.modelo;

/**
 * Un Pokémon de un entrenador.
 *
 * @author Roberto Fernández Sánchez
 */
public class Pokemon {

    public static final int NIVEL_MAXIMO = 100;
    public static final int NUMERO_MAXIMO = 1025;

    private int id;          // Identificador en la base de datos (0 si aún no se ha guardado)
    private int numero;      // Número de la Pokédex
    private String nombre;
    private Tipo tipo;
    private int nivel;

    public Pokemon(int numero, String nombre, Tipo tipo, int nivel) throws DatoInvalidoException {
        if (numero < 1 || numero > NUMERO_MAXIMO) {
            throw new DatoInvalidoException("El número de la Pokédex va del 1 al " + NUMERO_MAXIMO);
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoInvalidoException("El nombre no puede estar vacío");
        }
        if (nombre.trim().length() > 30) {
            throw new DatoInvalidoException("El nombre no puede tener más de 30 letras");
        }
        if (tipo == null) {
            throw new DatoInvalidoException("Hay que elegir un tipo");
        }
        comprobarNivel(nivel);
        this.numero = numero;
        this.nombre = nombre.trim();
        this.tipo = tipo;
        this.nivel = nivel;
    }

    /** Las subclases pueden cambiar qué niveles son válidos. */
    protected void comprobarNivel(int nivel) throws DatoInvalidoException {
        if (nivel < 1 || nivel > NIVEL_MAXIMO) {
            throw new DatoInvalidoException("El nivel va del 1 al " + NIVEL_MAXIMO);
        }
    }

    public void subirNivel() throws DatoInvalidoException {
        if (nivel == NIVEL_MAXIMO) {
            throw new DatoInvalidoException(nombre + " ya está al nivel máximo");
        }
        nivel++;
    }

    /** Fuerza de su ataque contra un rival: depende del nivel y de los tipos. */
    public double poderContra(Pokemon rival) {
        return nivel * tipo.eficaciaContra(rival.getTipo());
    }

    public boolean isLegendario() {
        return false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumero() {
        return numero;
    }

    public String getNombre() {
        return nombre;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public int getNivel() {
        return nivel;
    }

    @Override
    public String toString() {
        return "#" + numero + " " + nombre + " (" + tipo + ", nivel " + nivel + ")";
    }
}
