import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class PanelTareas extends JPanel {

    JButton enviar = new JButton("Enviar");
    JButton btnOpciones = new JButton("...");

    JTextField txtUsuario = new JTextField(10);

    JComboBox<String> comboCurso = new JComboBox<>(
        new String[]{"ED II", "CALCULO", "DSOO", "IDWeb",
                     "LINGUISTICA", "RN", "TND"}
    );

    JComboBox<String> comboEstado = new JComboBox<>(
        new String[]{"Pendiente", "Completada"}
    );

    // La prioridad se calcula automáticamente
    JComboBox<String> comboPrioridad = new JComboBox<>(
        new String[]{"Automática"}
    );

    JComboBox<String> comboTipo = new JComboBox<>(
        new String[]{"Casa", "Universidad", "Trabajo", "Personal"}
    );

    JTextArea txtDescripcion = new JTextArea();

    JFormattedTextField txtFechaInicio;
    JFormattedTextField txtFechaFinal;

    private GestorTarea gestor;
    private MenuDePendientes menu;

    public PanelTareas() {
        this(new GestorTarea(), null);
    }

    public PanelTareas(GestorTarea gestor, MenuDePendientes menu) {
        this.gestor = gestor;
        this.menu = menu;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)
        );

        JPanel panelEstado = new JPanel(new BorderLayout());
        panelEstado.setBorder(
            BorderFactory.createTitledBorder("Estado Tarea")
        );
        panelEstado.add(comboEstado, BorderLayout.CENTER);

        JLabel lblLogo = new JLabel("ALDAIR GOD", SwingConstants.CENTER);
        lblLogo.setFont(new Font("Arial", Font.BOLD, 16));

        JPanel panelUsuario = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        txtUsuario.setBorder(
            BorderFactory.createTitledBorder("Usuario")
        );
        panelUsuario.add(txtUsuario);
        panelUsuario.add(btnOpciones);

        panelSuperior.add(panelEstado, BorderLayout.WEST);
        panelSuperior.add(lblLogo, BorderLayout.CENTER);
        panelSuperior.add(panelUsuario, BorderLayout.EAST);

        JPanel panelCuerpo = new JPanel(new GridLayout(1, 2, 20, 0));
        panelCuerpo.setBorder(
            BorderFactory.createEmptyBorder(10, 0, 0, 0)
        );

        JPanel columnaIzquierda = new JPanel(new BorderLayout(0, 10));

        comboCurso.setEditable(true);

        JPanel panelCurso = new JPanel(new BorderLayout());
        panelCurso.setBorder(
            BorderFactory.createTitledBorder("Curso")
        );
        panelCurso.add(comboCurso, BorderLayout.CENTER);

        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);

        JScrollPane scrollDescripcion = new JScrollPane(txtDescripcion);
        scrollDescripcion.setBorder(
            BorderFactory.createTitledBorder("Descripción")
        );

        columnaIzquierda.add(panelCurso, BorderLayout.NORTH);
        columnaIzquierda.add(scrollDescripcion, BorderLayout.CENTER);

        JPanel columnaDerecha = new JPanel();
        columnaDerecha.setLayout(
            new BoxLayout(columnaDerecha, BoxLayout.Y_AXIS)
        );

        // El usuario no puede modificar la prioridad
        comboPrioridad.setEnabled(false);

        columnaDerecha.add(crearMiniMenu("Prioridad", comboPrioridad));
        columnaDerecha.add(Box.createVerticalStrut(5));

        columnaDerecha.add(crearMiniMenu("Tipo", comboTipo));
        columnaDerecha.add(Box.createVerticalStrut(20));

        columnaDerecha.add(crearCampoFecha("Fecha Inicio", true));
        columnaDerecha.add(Box.createVerticalStrut(5));

        columnaDerecha.add(crearCampoFecha("Fecha Final", false));
        columnaDerecha.add(Box.createVerticalStrut(5));

        columnaDerecha.add(crearLabelBorde("Tiempo Rest."));
        columnaDerecha.add(Box.createVerticalStrut(5));

        columnaDerecha.add(enviar);

        panelCuerpo.add(columnaIzquierda);
        panelCuerpo.add(columnaDerecha);

        add(panelSuperior, BorderLayout.NORTH);
        add(panelCuerpo, BorderLayout.CENTER);

        setListeners();

        // El usuario es el que inició sesión
        if (Usuario.getActual() != null) {
            txtUsuario.setText(Usuario.getActual().getNombre());
            txtUsuario.setEditable(false);
        }
    }

    private JPanel crearMiniMenu(
        String titulo, JComboBox<String> opciones
    ) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(titulo));

        opciones.setPreferredSize(new Dimension(150, 25));

        panel.add(opciones, BorderLayout.CENTER);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        return panel;
    }

    private JPanel crearCampoFecha(String titulo, boolean esInicio) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(titulo));

        try {
            MaskFormatter formato = new MaskFormatter("##/##/####");
            formato.setPlaceholderCharacter('_');

            JFormattedTextField fecha =
                new JFormattedTextField(formato);

            fecha.setPreferredSize(new Dimension(150, 25));

            if (esInicio) {
                txtFechaInicio = fecha;
                txtFechaInicio.setText(
                    LocalDate.now().format(
                        DateTimeFormatter.ofPattern("dd/MM/uuuu")
                    )
                );
                txtFechaInicio.setEditable(false);
            } else {
                txtFechaFinal = fecha;
            }

            panel.add(fecha, BorderLayout.CENTER);

        } catch (ParseException e) {
            System.out.println("Error: " + e.getMessage());
        }

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        return panel;
    }

    private JPanel crearLabelBorde(String titulo) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(titulo));

        JLabel etiqueta = new JLabel(" ");
        panel.add(etiqueta, BorderLayout.CENTER);

        return panel;
    }

    public void setListeners() {

        enviar.addActionListener(e -> {

            // Obtener los datos del formulario
            String nombreUsuario = txtUsuario.getText().trim();

            String curso = comboCurso.getSelectedItem() == null
                ? ""
                : comboCurso.getSelectedItem().toString().trim();

            String descripcion = txtDescripcion.getText().trim();
            String tipo = comboTipo.getSelectedItem().toString();
            String estado = comboEstado.getSelectedItem().toString();

            String fechaTexto = txtFechaFinal.getText().trim();

            // Validar campos
            if (nombreUsuario.isEmpty()
                    || curso.isEmpty()
                    || descripcion.isEmpty()
                    || fechaTexto.contains("_")) {

                JOptionPane.showMessageDialog(
                    this,
                    "Completa el usuario, curso, descripción y fecha final."
                );
                return;
            }

            // Buscar al usuario registrado
            Usuario usuario = Usuario.buscarUsuario(nombreUsuario);

            if (usuario == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "No existe un usuario registrado con ese nombre."
                );
                return;
            }

            try {
                // Convertir la fecha escrita
                DateTimeFormatter formato =
                    DateTimeFormatter.ofPattern("dd/MM/uuuu")
                        .withResolverStyle(ResolverStyle.STRICT);

                LocalDate fecha = LocalDate.parse(fechaTexto, formato);
                if (fecha.isBefore(LocalDate.now())) {
                    JOptionPane.showMessageDialog(this, "La fecha final no puede ser anterior a hoy.");
                    return;
                }

                // Crear los objetos necesarios
                Fecha_Final fechaFinal = new Fecha_Final(
                    fecha.getYear(),
                    fecha.getMonthValue(),
                    fecha.getDayOfMonth(),
                    23, 59, 0
                );

                Curso materia = new Curso(curso, 0);

                Categoria categoria = new Categoria(tipo, materia);

                // Crear la tarea
                Tarea nuevaTarea = new Tarea(
                    curso,
                    descripcion,
                    usuario,
                    categoria,
                    fechaFinal
                );

                // Registrar el estado elegido
                if (estado.equals("Completada")) {
                    nuevaTarea.marcarCompletada();
                }
                // Agregar al gestor compartido
                gestor.agregarTarea(nuevaTarea);
                // Actualizar el menú
                for (java.awt.Frame f : java.awt.Frame.getFrames()) {
                    if (f instanceof MenuDePendientes) {
                        ((MenuDePendientes) f).refrescar();
                    }
                }
                JOptionPane.showMessageDialog(
                    this,
                    "¡Tarea registrada correctamente!"
                );

                // Limpiar algunos campos
                txtDescripcion.setText("");
                txtFechaFinal.setValue(null);
                comboEstado.setSelectedIndex(0);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "La fecha no es válida. Usa el formato DD/MM/AAAA."
                );
            }
        });
    }
}
