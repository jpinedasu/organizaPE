import javax.swing.*;
import javax.swing.text.MaskFormatter;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.text.ParseException;

public class PanelTareas extends JPanel {
    JButton enviar = new JButton ("Enviar");
    
    public PanelTareas() {
        // Usamos un BorderLayout principal para separar la cabecera del cuerpo
        setLayout(new BorderLayout(10, 10)); 
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15)); // Margen alrededor de todo el panel

        // ==========================================
        // 1. BARRA SUPERIOR (Header)
        // ==========================================
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));

        // Izquierda
        JTextField txtEstado = new JTextField(15);
        txtEstado.setBorder(BorderFactory.createTitledBorder("Estado Tarea"));
        
        // Centro: Logo
        JLabel lblLogo = new JLabel("ALDAIR GOD", SwingConstants.CENTER);
        lblLogo.setFont(new Font("Arial", Font.BOLD, 16));

        // Derecha: Usuario y Opciones
        JPanel panelUsuario = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JTextField txtUsuario = new JTextField(10);
        txtUsuario.setBorder(BorderFactory.createTitledBorder("Usuario"));
        JButton btnOpciones = new JButton("..."); // El botón de "Opciones de modif."
        
        panelUsuario.add(txtUsuario);
        panelUsuario.add(btnOpciones);

        panelSuperior.add(txtEstado, BorderLayout.WEST);
        panelSuperior.add(lblLogo, BorderLayout.CENTER);
        panelSuperior.add(panelUsuario, BorderLayout.EAST);

        // ==========================================
        // 2. CUERPO PRINCIPAL (Dos columnas)
        // ==========================================
        // Usamos un GridLayout de 1 fila y 2 columnas
        JPanel panelCuerpo = new JPanel(new GridLayout(1, 2, 20, 0)); 
        panelCuerpo.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        // --- COLUMNA IZQUIERDA ---
        JPanel columnaIzquierda = new JPanel(new BorderLayout(0, 10));
        
        JTextField txtCurso = new JTextField();
        txtCurso.setBorder(BorderFactory.createTitledBorder("Curso"));
        
        JTextArea txtDescripcion = new JTextArea();
        JScrollPane scrollDescripcion = new JScrollPane(txtDescripcion);
        scrollDescripcion.setBorder(BorderFactory.createTitledBorder("Descripción"));

        columnaIzquierda.add(txtCurso, BorderLayout.NORTH);
        columnaIzquierda.add(scrollDescripcion, BorderLayout.CENTER);

        // --- COLUMNA DERECHA ---
        // Usamos un BoxLayout vertical para apilar los campos
        JPanel columnaDerecha = new JPanel();
        columnaDerecha.setLayout(new BoxLayout(columnaDerecha, BoxLayout.Y_AXIS));

        ArrayList<String> prioridadOpciones = new ArrayList<>(List.of("Alta", "Media", "Baja"));
        columnaDerecha.add(crearMiniMenu("Prioridad",prioridadOpciones));
        columnaDerecha.add(Box.createVerticalStrut(5));
        ArrayList<String> tipoOpciones = new ArrayList<>(List.of("Casa", "Universidad", "Trabajo", "Personal"));
        columnaDerecha.add(crearMiniMenu("Tipo",tipoOpciones));
        columnaDerecha.add(Box.createVerticalStrut(20));
        
        
        columnaDerecha.add(crearCampoFecha("Fecha Inicio"));
        columnaDerecha.add(Box.createVerticalStrut(5));
        columnaDerecha.add(crearCampoFecha("Fecha Final"));
        columnaDerecha.add(Box.createVerticalStrut(5));
        columnaDerecha.add(crearLabelBorde("Tiempo Rest."));
        columnaDerecha.add(enviar);
        
        // Añadir columnas al cuerpo
        panelCuerpo.add(columnaIzquierda);
        panelCuerpo.add(columnaDerecha);
        
        
        // ==========================================
        // ENSAMBLAR TODO EN EL PANEL PRINCIPAL
        // ==========================================
        add(panelSuperior, BorderLayout.NORTH);
        add(panelCuerpo, BorderLayout.CENTER);
        
        setListeners();
        
        setVisible(true);
    }

    // Método auxiliar para crear rápidamente los campos de la derecha y no repetir código
    private JPanel crearCampoPequeno(String titulo) {
        JPanel panel = new JPanel(new BorderLayout());
        JTextField textField = new JTextField();
        panel.setBorder(BorderFactory.createTitledBorder(titulo));
        panel.add(textField, BorderLayout.CENTER);
        // Limitar la altura para que no se estiren feo con el BoxLayout
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45)); 
        return panel;
    }
    
    private JPanel crearLabelBorde(String titulo) {
    	JPanel panel = new JPanel(new BorderLayout());
    	JLabel msg = new JLabel();
    	panel.setBorder(BorderFactory.createTitledBorder(titulo));
    	panel.add(msg, BorderLayout.CENTER);
    	// Limitar la altura para que no se estiren feo con el BoxLayout
    	panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45)); 
    	return panel;
    }
    
    private JPanel crearCampoFecha(String titulo) {
        JPanel panel = new JPanel(new BorderLayout());
        JFormattedTextField dateField;
        
        try {
            MaskFormatter mascara = new MaskFormatter("##/##/####");
            mascara.setPlaceholderCharacter('_');
            dateField = new JFormattedTextField(mascara);
        } 
        
        catch (ParseException e) {
            dateField = new JFormattedTextField();
        }

        panel.setBorder(BorderFactory.createTitledBorder(titulo));
        panel.add(dateField, BorderLayout.CENTER);
        
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45)); 
        return panel;
    }
    
    private JPanel crearMiniMenu(String titulo, ArrayList<String> opcion) {
    	
    	JPanel panel = new JPanel(new BorderLayout());
    	JComboBox<String> opciones = new JComboBox<>(opcion.toArray(new String[0]));

    	panel.setBorder(BorderFactory.createTitledBorder(titulo));
    	panel.add(opciones, BorderLayout.CENTER);
    	
    	// Limitar la altura para que no se estiren feo con el BoxLayout
    	panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45)); 
    	return panel;
    
    }

    // Método main para probar cómo se ve
    public static void main (String [] args) {    
        JFrame ventana = new JFrame("Detalle de Tarea");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Le damos un tamaño más grande y rectangular como en tu dibujo
        ventana.setSize(800, 450); 
        
        PanelTareas miPanel = new PanelTareas();
        ventana.add(miPanel);
        
        ventana.setLocationRelativeTo(null); // Centrar en pantalla
        ventana.setVisible(true);
    }
    
    public void setListeners(){
    		
    		
    }
}