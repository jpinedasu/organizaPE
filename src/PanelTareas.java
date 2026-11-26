import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;

public class PanelTareas extends JPanel {
    // BOTONES
    JButton enviar = new JButton("Enviar");
    JButton btnOpciones = new JButton("...");

    // CAMPOS DE TEXTO
    JTextField txtEstado = new JTextField(15);
    JTextField txtUsuario = new JTextField(10);
    JTextField txtCurso = new JTextField();
    JTextArea txtDescripcion = new JTextArea();
    // MENUS DESPLEGABLES
    JComboBox<String> comboPrioridad =
        new JComboBox<>(new String[]{"Alta", "Media", "Baja"});

    JComboBox<String> comboTipo =
        new JComboBox<>(new String[]{
            "Casa", "Universidad", "Trabajo", "Personal"
        });
    public PanelTareas() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY)
        );
        // IZQUIERDA
        txtEstado.setBorder(
            BorderFactory.createTitledBorder("Estado Tarea")
        );

        // CENTRO: LOGO
        JLabel lblLogo = new JLabel(
            "ALDAIR GOD", SwingConstants.CENTER
        );
        lblLogo.setFont(new Font("Arial", Font.BOLD, 16));
        // DERECHA: USUARIO Y OPCIONES
        JPanel panelUsuario = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );

        txtUsuario.setBorder(
            BorderFactory.createTitledBorder("Usuario")
        );
        panelUsuario.add(txtUsuario);
        panelUsuario.add(btnOpciones);
        panelSuperior.add(txtEstado, BorderLayout.WEST);
        panelSuperior.add(lblLogo, BorderLayout.CENTER);
        panelSuperior.add(panelUsuario, BorderLayout.EAST);

        // CUERPO
        JPanel panelCuerpo = new JPanel(
            new GridLayout(1, 2, 20, 0)
        );

        panelCuerpo.setBorder(
            BorderFactory.createEmptyBorder(10, 0, 0, 0)
        );

        //COLUMNA IZQUIERDA
        JPanel columnaIzquierda = new JPanel(
            new BorderLayout(0, 10)
        );

        txtCurso.setBorder(
            BorderFactory.createTitledBorder("Curso")
        );

        JScrollPane scrollDescripcion = new JScrollPane(
            txtDescripcion
        );

        scrollDescripcion.setBorder(
            BorderFactory.createTitledBorder("Descripción")
        );

        columnaIzquierda.add(txtCurso, BorderLayout.NORTH);
        columnaIzquierda.add(scrollDescripcion, BorderLayout.CENTER);

        //COLUMNA DERECHA
        JPanel columnaDerecha = new JPanel();

        columnaDerecha.setLayout(
            new BoxLayout(columnaDerecha, BoxLayout.Y_AXIS)
        );

        columnaDerecha.add(
            crearMiniMenu("Prioridad", comboPrioridad)
        );

        columnaDerecha.add(Box.createVerticalStrut(5));

        columnaDerecha.add(
            crearMiniMenu("Tipo", comboTipo)
        );

        columnaDerecha.add(Box.createVerticalStrut(20));

        columnaDerecha.add(crearCampoFecha("Fecha Inicio"));
        columnaDerecha.add(Box.createVerticalStrut(5));

        columnaDerecha.add(crearCampoFecha("Fecha Final"));
        columnaDerecha.add(Box.createVerticalStrut(5));

        columnaDerecha.add(crearLabelBorde("Tiempo Rest."));
        columnaDerecha.add(enviar);

        panelCuerpo.add(columnaIzquierda);
        panelCuerpo.add(columnaDerecha);

        add(panelSuperior, BorderLayout.NORTH);
        add(panelCuerpo, BorderLayout.CENTER);

        setListeners();

        setVisible(true);
    }
    private JPanel crearCampoPequeno(String titulo) {

        JPanel panel = new JPanel(new BorderLayout());

        JTextField textField = new JTextField();

        panel.setBorder(
            BorderFactory.createTitledBorder(titulo)
        );

        panel.add(textField, BorderLayout.CENTER);

        panel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 45)
        );

        return panel;
    }
    private JPanel crearLabelBorde(String titulo) {

        JPanel panel = new JPanel(new BorderLayout());

        JLabel msg = new JLabel();

        panel.setBorder(
            BorderFactory.createTitledBorder(titulo)
        );

        panel.add(msg, BorderLayout.CENTER);

        panel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 45)
        );

        return panel;
    }
    private JPanel crearCampoFecha(String titulo) {

        JPanel panel = new JPanel(new BorderLayout());

        JFormattedTextField dateField;
        try {

            MaskFormatter mascara =
                new MaskFormatter("##/##/####");

            mascara.setPlaceholderCharacter('_');

            dateField = new JFormattedTextField(mascara);

        } catch (ParseException e) {

            dateField = new JFormattedTextField();
        }
        panel.setBorder(
            BorderFactory.createTitledBorder(titulo)
        );
        panel.add(dateField, BorderLayout.CENTER);

        panel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 45)
        );

        return panel;
    }
    private JPanel crearMiniMenu(
        String titulo, JComboBox<String> opciones) {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBorder(
            BorderFactory.createTitledBorder(titulo)
        );

        panel.add(opciones, BorderLayout.CENTER);

        panel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 45)
        );

        return panel;
    }
    // EVENTOS DE LOS BOTONES
    public void setListeners() {
    enviar.addActionListener(e -> {
        // Obtener los datos del formulario
        String curso = txtCurso.getText();
        String descripcion = txtDescripcion.getText();
        String prioridad =
            comboPrioridad.getSelectedItem().toString();
        String tipo =
            comboTipo.getSelectedItem().toString();

        // Comprobamos los campos obligatorios
        if (curso.trim().isEmpty() ||
            descripcion.trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Completa el curso y la descripción."
            );

            return;
        }
        // Mostramos los datos ingresados
        JOptionPane.showMessageDialog(
            this,
            "Tarea registrada:\n" +
            "Curso: " + curso +
            "Descripción: " + descripcion +
            "Prioridad: " + prioridad +
            "Tipo: " + tipo
        );

    });

}
    // MAIN DE PRUEBA
    public static void main(String[] args) {

        JFrame ventana = new JFrame("Detalle de Tarea");

        ventana.setDefaultCloseOperation(
            JFrame.EXIT_ON_CLOSE
        );
        ventana.setSize(800, 450);
        PanelTareas miPanel = new PanelTareas();
        ventana.add(miPanel);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}