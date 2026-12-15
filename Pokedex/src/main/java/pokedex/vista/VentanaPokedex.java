package pokedex.vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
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
 * Versión con ventana de la Pokédex, hecha con Swing.
 * La clase implementa ActionListener: cuando se pulsa un botón se llama
 * a actionPerformed y ahí miramos qué botón ha sido.
 *
 * @author Roberto Fernández Sánchez
 */
public class VentanaPokedex extends JFrame implements ActionListener {

    private EntrenadorDAO entrenadorDAO = new EntrenadorDAO();
    private PokemonDAO pokemonDAO = new PokemonDAO();
    private ArrayList<Entrenador> entrenadores = new ArrayList<>();
    private boolean cargando = false; // Evita reaccionar mientras se rellena la lista de entrenadores

    // Parte de arriba: elegir entrenador
    private JComboBox<Entrenador> cbEntrenador = new JComboBox<>();
    private JButton btnNuevoEntrenador = new JButton("Nuevo entrenador");
    private JButton btnBorrarEntrenador = new JButton("Borrar entrenador");

    // Centro: tabla con el equipo
    private DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"Nº", "Nombre", "Tipo", "Nivel", "Legendario"}, 0);
    private JTable tabla = new JTable(modelo);
    private JLabel lblResumen = new JLabel(" ");

    // Abajo: formulario para capturar y botones de acciones
    private JTextField txtNombre = new JTextField(10);
    private JTextField txtNumero = new JTextField(4);
    private JComboBox<Tipo> cbTipo = new JComboBox<>(Tipo.values());
    private JTextField txtNivel = new JTextField(3);
    private JCheckBox chkLegendario = new JCheckBox("Legendario");
    private JButton btnCapturar = new JButton("Capturar");
    private JButton btnSubirNivel = new JButton("Subir nivel");
    private JButton btnLiberar = new JButton("Liberar");
    private JButton btnCombate = new JButton("Combate");
    private JButton btnFichero = new JButton("Guardar en fichero");

    public VentanaPokedex() {
        super("Pokédex");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 440);
        setLocationRelativeTo(null); // Centrada en la pantalla
        setLayout(new BorderLayout(5, 5));

        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT));
        arriba.add(new JLabel("Entrenador:"));
        arriba.add(cbEntrenador);
        arriba.add(btnNuevoEntrenador);
        arriba.add(btnBorrarEntrenador);
        add(arriba, BorderLayout.NORTH);

        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setDefaultEditor(Object.class, null); // Las celdas no se pueden editar escribiendo
        JPanel centro = new JPanel(new BorderLayout());
        centro.add(new JScrollPane(tabla), BorderLayout.CENTER);
        centro.add(lblResumen, BorderLayout.SOUTH);
        add(centro, BorderLayout.CENTER);

        JPanel formulario = new JPanel(new FlowLayout(FlowLayout.LEFT));
        formulario.setBorder(BorderFactory.createTitledBorder("Capturar un Pokémon"));
        formulario.add(new JLabel("Nombre"));
        formulario.add(txtNombre);
        formulario.add(new JLabel("Nº"));
        formulario.add(txtNumero);
        formulario.add(new JLabel("Tipo"));
        formulario.add(cbTipo);
        formulario.add(new JLabel("Nivel"));
        formulario.add(txtNivel);
        formulario.add(chkLegendario);
        formulario.add(btnCapturar);

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        acciones.setBorder(BorderFactory.createTitledBorder("Con el Pokémon seleccionado en la tabla"));
        acciones.add(btnSubirNivel);
        acciones.add(btnLiberar);
        acciones.add(btnCombate);
        acciones.add(btnFichero);

        JPanel abajo = new JPanel(new GridLayout(2, 1));
        abajo.add(formulario);
        abajo.add(acciones);
        add(abajo, BorderLayout.SOUTH);

        // Todos los botones y la lista avisan a esta misma clase
        cbEntrenador.addActionListener(this);
        btnNuevoEntrenador.addActionListener(this);
        btnBorrarEntrenador.addActionListener(this);
        btnCapturar.addActionListener(this);
        btnSubirNivel.addActionListener(this);
        btnLiberar.addActionListener(this);
        btnCombate.addActionListener(this);
        btnFichero.addActionListener(this);

        cargarEntrenadores(0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (cargando) {
            return;
        }
        Object boton = e.getSource();
        try {
            if (boton == cbEntrenador) {
                mostrarEquipo();
            } else if (boton == btnNuevoEntrenador) {
                nuevoEntrenador();
            } else if (boton == btnBorrarEntrenador) {
                borrarEntrenador();
            } else if (boton == btnCapturar) {
                capturar();
            } else if (boton == btnSubirNivel) {
                subirNivel();
            } else if (boton == btnLiberar) {
                liberar();
            } else if (boton == btnCombate) {
                combate();
            } else if (boton == btnFichero) {
                guardarFichero();
            }
        } catch (SQLException ex) {
            error("Error con la base de datos: " + ex.getMessage()
                    + "\nComprueba que MySQL está arrancado y que has ejecutado sql/pokedex.sql");
        }
    }

    // ---------- Acciones ----------

    private void nuevoEntrenador() throws SQLException {
        String nombre = JOptionPane.showInputDialog(this, "Nombre del entrenador:");
        if (nombre == null) {
            return; // Ha pulsado Cancelar
        }
        try {
            Entrenador nuevo = new Entrenador(nombre);
            entrenadorDAO.insertar(nuevo);
            cargarEntrenadores(nuevo.getId());
        } catch (DatoInvalidoException ex) {
            error(ex.getMessage());
        }
    }

    private void borrarEntrenador() throws SQLException {
        Entrenador ent = entrenadorElegido();
        if (ent == null) {
            return;
        }
        int resp = JOptionPane.showConfirmDialog(this,
                "Se borrará a " + ent.getNombre() + " y sus " + ent.getEquipo().size() + " Pokémon. ¿Seguro?",
                "Borrar entrenador", JOptionPane.YES_NO_OPTION);
        if (resp == JOptionPane.YES_OPTION) {
            entrenadorDAO.borrar(ent);
            cargarEntrenadores(0);
        }
    }

    private void capturar() throws SQLException {
        Entrenador ent = entrenadorElegido();
        if (ent == null) {
            return;
        }
        int numero, nivel;
        try {
            numero = Integer.parseInt(txtNumero.getText().trim());
            nivel = Integer.parseInt(txtNivel.getText().trim());
        } catch (NumberFormatException ex) {
            error("El número y el nivel tienen que ser números enteros");
            return;
        }
        Tipo tipo = (Tipo) cbTipo.getSelectedItem();
        try {
            Pokemon p;
            if (chkLegendario.isSelected()) {
                p = new PokemonLegendario(numero, txtNombre.getText(), tipo, nivel);
            } else {
                p = new Pokemon(numero, txtNombre.getText(), tipo, nivel);
            }
            ent.capturar(p);
            pokemonDAO.insertar(p, ent.getId());
            txtNombre.setText("");
            txtNumero.setText("");
            txtNivel.setText("");
            chkLegendario.setSelected(false);
            cargarEntrenadores(ent.getId());
        } catch (DatoInvalidoException ex) {
            error(ex.getMessage());
        } catch (EquipoLlenoException ex) {
            error(ex.getMessage());
        }
    }

    private void subirNivel() throws SQLException {
        Pokemon p = pokemonElegido();
        if (p == null) {
            return;
        }
        try {
            p.subirNivel();
            pokemonDAO.actualizarNivel(p);
            cargarEntrenadores(entrenadorElegido().getId());
        } catch (DatoInvalidoException ex) {
            error(ex.getMessage());
        }
    }

    private void liberar() throws SQLException {
        Pokemon p = pokemonElegido();
        if (p == null) {
            return;
        }
        int resp = JOptionPane.showConfirmDialog(this, "¿Liberar a " + p.getNombre() + "?",
                "Liberar", JOptionPane.YES_NO_OPTION);
        if (resp == JOptionPane.YES_OPTION) {
            pokemonDAO.borrar(p);
            cargarEntrenadores(entrenadorElegido().getId());
        }
    }

    private void combate() throws SQLException {
        Entrenador ent = entrenadorElegido();
        Pokemon p1 = pokemonElegido();
        if (p1 == null) {
            return;
        }
        // Rivales posibles: los Pokémon de los demás entrenadores
        ArrayList<Pokemon> rivales = new ArrayList<>();
        ArrayList<String> textos = new ArrayList<>();
        for (Entrenador otro : entrenadores) {
            if (otro.getId() != ent.getId()) {
                for (Pokemon p : otro.getEquipo()) {
                    rivales.add(p);
                    textos.add(otro.getNombre() + ": " + p);
                }
            }
        }
        if (rivales.isEmpty()) {
            error("No hay Pokémon de otros entrenadores contra los que combatir");
            return;
        }
        Object elegido = JOptionPane.showInputDialog(this, "¿Contra quién lucha " + p1.getNombre() + "?",
                "Combate", JOptionPane.QUESTION_MESSAGE, null, textos.toArray(), textos.get(0));
        if (elegido == null) {
            return;
        }
        Pokemon p2 = rivales.get(textos.indexOf(elegido));
        Combate combate = new Combate(p1, p2);
        Pokemon ganador = combate.luchar();
        String resultado = p1.getNombre() + " ataca con " + combate.getAtaque1() + " de poder\n"
                + p2.getNombre() + " ataca con " + combate.getAtaque2() + " de poder\n\n"
                + "¡Gana " + ganador.getNombre() + "!";
        try {
            ganador.subirNivel();
            pokemonDAO.actualizarNivel(ganador);
            resultado += " Sube al nivel " + ganador.getNivel();
        } catch (DatoInvalidoException ex) {
            resultado += " (" + ex.getMessage() + ")";
        }
        JOptionPane.showMessageDialog(this, resultado, "Combate", JOptionPane.INFORMATION_MESSAGE);
        cargarEntrenadores(ent.getId());
    }

    private void guardarFichero() {
        Entrenador ent = entrenadorElegido();
        if (ent == null) {
            return;
        }
        try {
            String fichero = FicheroEquipo.guardar(ent);
            JOptionPane.showMessageDialog(this, "Equipo guardado en " + fichero);
        } catch (IOException ex) {
            error("No se ha podido escribir el fichero: " + ex.getMessage());
        }
    }

    // ---------- Métodos de ayuda ----------

    /** Vuelve a leer los entrenadores de la base de datos y deja elegido el del id indicado. */
    private void cargarEntrenadores(int idElegido) {
        try {
            entrenadores = entrenadorDAO.listar();
        } catch (SQLException ex) {
            entrenadores = new ArrayList<>();
            error("No se puede conectar con la base de datos: " + ex.getMessage()
                    + "\nComprueba que MySQL está arrancado y que has ejecutado sql/pokedex.sql");
        }
        cargando = true;
        cbEntrenador.removeAllItems();
        for (Entrenador ent : entrenadores) {
            cbEntrenador.addItem(ent);
            if (ent.getId() == idElegido) {
                cbEntrenador.setSelectedItem(ent);
            }
        }
        cargando = false;
        mostrarEquipo();
    }

    private void mostrarEquipo() {
        modelo.setRowCount(0); // Vacía la tabla
        Entrenador ent = entrenadorElegido();
        if (ent == null) {
            lblResumen.setText(" Crea un entrenador para empezar");
            return;
        }
        for (Pokemon p : ent.getEquipo()) {
            String legendario = "No";
            if (p.isLegendario()) {
                legendario = "Sí";
            }
            modelo.addRow(new Object[]{p.getNumero(), p.getNombre(), p.getTipo(), p.getNivel(), legendario});
        }
        lblResumen.setText(" " + ent.getEquipo().size() + " de " + Entrenador.MAXIMO_EQUIPO
                + " Pokémon   ·   nivel medio " + Math.round(ent.nivelMedio() * 10) / 10.0);
    }

    private Entrenador entrenadorElegido() {
        return (Entrenador) cbEntrenador.getSelectedItem();
    }

    private Pokemon pokemonElegido() {
        Entrenador ent = entrenadorElegido();
        int fila = tabla.getSelectedRow();
        if (ent == null || fila == -1) {
            error("Selecciona primero un Pokémon en la tabla");
            return null;
        }
        return ent.getEquipo().get(fila);
    }

    private void error(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
