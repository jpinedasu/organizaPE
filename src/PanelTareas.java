import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;

public class PanelTareas extends JPanel {

    // Botones
    JButton enviar = new JButton("Enviar");
    JButton btnOpciones = new JButton("...");

    // Datos del usuario
    JTextField txtUsuario = new JTextField(10);

    // Cursos disponibles y personalizados
    JComboBox<String> comboCurso = new JComboBox<>(
        new String[]{
            "ED II",
            "CALCULO",
            "DSOO",
            "IDWeb",
            "LINGUISTICA",
            "RN",
            "TND"
        }
    );

    // Estado de la tarea
    JComboBox<String> comboEstado = new JComboBox<>(
        new String[]{
            "Pendiente",
            "Completada"
        }
    );

    // Prioridad y tipo
    JComboBox<String> comboPrioridad = new JComboBox<>(
        new String[]{"Alta", "Media", "Baja"}
    );

    JComboBox<String> comboTipo = new JComboBox<>(
        new String[]{"Casa", "Universidad", "Trabajo", "Personal"}
    );

    // Descripcion
    JTextArea txtDescripcion = new JTextArea();

    // Gestor de tareas
    GestorTarea gestor = new GestorTarea();

    public PanelTareas() {

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // PANEL SUPERIOR
        JPanel panelSuperior = new JPanel(new BorderLayout());

        panelSuperior.setBorder(
            BorderFactory.createMatteBorder(
                0, 0, 2, 0, Color.GRAY
            )
        );

        JPanel panelEstado = new JPanel(new BorderLayout());
        panelEstado.setBorder(
            BorderFactory.createTitledBorder("Estado Tarea")
        );

        panelEstado.add(comboEstado, BorderLayout.CENTER);

        JLabel lblLogo = new JLabel(
            "ALDAIR GOD",
            SwingConstants.CENTER
        );

        lblLogo.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        JPanel panelUsuario = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );

        txtUsuario.setBorder(
            BorderFactory.createTitledBorder("Usuario")
        );

        panelUsuario.add(txtUsuario);
        panelUsuario.add(btnOpciones);

        panelSuperior.add(panelEstado, BorderLayout.WEST);
        panelSuperior.add(lblLogo, BorderLayout.CENTER);
        panelSuperior.add(panelUsuario, BorderLayout.EAST);


        // PANEL CENTRAL
        JPanel panelCuerpo = new JPanel(
            new GridLayout(1, 2, 20, 0)
        );

        panelCuerpo.setBorder(
            BorderFactory.createEmptyBorder(10, 0, 0, 0)
        );


        // COLUMNA IZQUIERDA
        JPanel columnaIzquierda = new JPanel(
            new BorderLayout(0, 10)
        );

        comboCurso.setEditable(true);

        JPanel panelCurso = new JPanel(new BorderLayout());

        panelCurso.setBorder(
            BorderFactory.createTitledBorder("Curso")
        );

        panelCurso.add(comboCurso, BorderLayout.CENTER);

        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);

        JScrollPane scrollDescripcion = new JScrollPane(
            txtDescripcion
        );

        scrollDescripcion.setBorder(
            BorderFactory.createTitledBorder("Descripción")
        );

        columnaIzquierda.add(
            panelCurso,
            BorderLayout.NORTH
        );

        columnaIzquierda.add(
            scrollDescripcion,
            BorderLayout.CENTER
        );


        // COLUMNA DERECHA
        JPanel columnaDerecha = new JPanel();

        columnaDerecha.setLayout(
            new BoxLayout(columnaDerecha, BoxLayout.Y_AXIS)
        );

        columnaDerecha.add(
            crearMiniMenu("Prioridad", comboPrioridad)
        );

        columnaDerecha.add(
            Box.createVerticalStrut(5)
        );

        columnaDerecha.add(
            crearMiniMenu("Tipo", comboTipo)
        );

        columnaDerecha.add(
            Box.createVerticalStrut(20)
        );

        columnaDerecha.add(
            crearCampoFecha("Fecha Inicio")
        );

        columnaDerecha.add(
            Box.createVerticalStrut(5)
        );

        columnaDerecha.add(
            crearCampoFecha("Fecha Final")
        );

        columnaDerecha.add(
            Box.createVerticalStrut(5)
        );

        columnaDerecha.add(
            crearLabelBorde("Tiempo Rest.")
        );

        columnaDerecha.add(
            Box.createVerticalStrut(5)
        );

        columnaDerecha.add(enviar);


        // AGREGAR COLUMNAS
        panelCuerpo.add(columnaIzquierda);
        panelCuerpo.add(columnaDerecha);

        add(panelSuperior, BorderLayout.NORTH);
        add(panelCuerpo, BorderLayout.CENTER);

        setListeners();

    }


    // CREAR DESPLEGABLES
    private JPanel crearMiniMenu(String titulo, JComboBox<String> opciones) {

    JPanel panel = new JPanel(new BorderLayout());

    panel.setBorder(
        BorderFactory.createTitledBorder(titulo)
    );

    opciones.setPreferredSize(new Dimension(150, 25));

    panel.add(opciones, BorderLayout.CENTER);

    panel.setAlignmentX(Component.LEFT_ALIGNMENT);
    panel.setMaximumSize(
        new Dimension(Integer.MAX_VALUE, 60)
    );

    return panel;
    }


    // CREAR CAMPOS DE FECHA
    private JPanel crearCampoFecha(String titulo) {

    JPanel panel = new JPanel(new BorderLayout());

    panel.setBorder(
        BorderFactory.createTitledBorder(titulo)
    );

    try {
        MaskFormatter formato = new MaskFormatter("##/##/####");
        formato.setPlaceholderCharacter('_');

        JFormattedTextField fecha = new JFormattedTextField(formato);

        fecha.setPreferredSize(new Dimension(150, 25));

        panel.add(fecha, BorderLayout.CENTER);

    } catch (ParseException e) {
        System.out.println("Error: " + e.getMessage());
    }

    panel.setAlignmentX(Component.LEFT_ALIGNMENT);
    panel.setMaximumSize(
        new Dimension(Integer.MAX_VALUE, 60)
    );

    return panel;
    }


    // CREAR ETIQUETAS CON BORDE
    private JPanel crearLabelBorde(String titulo) {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBorder(
            BorderFactory.createTitledBorder(titulo)
        );

        JLabel etiqueta = new JLabel(" ");

        panel.add(etiqueta, BorderLayout.CENTER);

        return panel;
    }


    // EVENTOS DE LOS BOTONES
    public void setListeners() {

        enviar.addActionListener(e -> {

            String curso = comboCurso.getSelectedItem().toString();
            String estado = comboEstado.getSelectedItem().toString();
            String descripcion = txtDescripcion.getText().trim();
            String prioridad = comboPrioridad.getSelectedItem().toString();
            String tipo = comboTipo.getSelectedItem().toString();

            if (curso.trim().isEmpty() || descripcion.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Completa el curso y la descripción."
                );

                return;
            }

            JOptionPane.showMessageDialog(
                this,
                "Datos de la tarea:\n" +
                "Curso: " + curso +
                "\nEstado: " + estado +
                "\nDescripción: " + descripcion +
                "\nPrioridad: " + prioridad +
                "\nTipo: " + tipo
            );

        });

    }


    // PRUEBA DE LA VENTANA
    public static void main(String[] args) {

        JFrame ventana = new JFrame("Detalle de Tarea");

        ventana.setDefaultCloseOperation(
            JFrame.EXIT_ON_CLOSE
        );

        ventana.setSize(1000, 600);

        ventana.setLocationRelativeTo(null);

        ventana.add(new PanelTareas());

        ventana.setVisible(true);
    }

}