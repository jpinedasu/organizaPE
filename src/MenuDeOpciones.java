import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class MenuDeOpciones extends JFrame {
    JButton addTarea = new JButton("Nueva Tarea");
    JButton borrarTarea = new JButton("Borrar Tarea");
    JButton addRecordatorio = new JButton("Recordatorio");
    JButton personalizar = new JButton("Personalizar");
    JButton cambiarCuenta = new JButton("Cambiar de Cuenta");
    JButton cerrarSesion = new JButton("Cerrar Sesion");
    JPanel panelContenedor = new JPanel();
    JButton[] botones = {
        addTarea,
        borrarTarea,
        addRecordatorio,
        personalizar,
        cambiarCuenta,
        cerrarSesion
    };

    public MenuDeOpciones() {
        setTitle("Menu de Opciones");
        setSize(500, 600);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setTamBtn();
        setElements();
        configurarBotones();
        panelContenedor.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                    0, 0, 0, 2, Color.GRAY
                ),
                new EmptyBorder(15, 15, 15, 15)
            )
        );
        setVisible(true);
    }

    // Establece el tamaño de los botones
    public void setTamBtn() {
        Dimension btnTam = new Dimension(180, 40);
        for (JButton btn : botones) {
            btn.setPreferredSize(btnTam);
            btn.setMinimumSize(btnTam);
            btn.setMaximumSize(btnTam);
        }
    }

    // Organiza los componentes del menu
    public void setElements() {
        panelContenedor.setLayout(
            new BoxLayout(
                panelContenedor,
                BoxLayout.Y_AXIS
            )
        );
        panelContenedor.add(addTarea);
        panelContenedor.add(Box.createVerticalStrut(10));
        panelContenedor.add(borrarTarea);
        panelContenedor.add(Box.createVerticalStrut(10));
        panelContenedor.add(addRecordatorio);
        panelContenedor.add(Box.createVerticalStrut(10));
        panelContenedor.add(personalizar);
        panelContenedor.add(Box.createVerticalStrut(10));
        panelContenedor.add(Box.createVerticalGlue());
        panelContenedor.add(cambiarCuenta);
        panelContenedor.add(cerrarSesion);
        add(panelContenedor, BorderLayout.WEST);
    }

    // Configura las acciones de los botones
    public void configurarBotones() {

        // BOTON NUEVA TAREA
        addTarea.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                JOptionPane.showMessageDialog(
                    MenuDeOpciones.this,
                    "Abriendo formulario para Nueva Tarea"
                );
            }
        });

        // BOTON BORRAR TAREA
        borrarTarea.addActionListener(e -> {
            String idTarea = JOptionPane.showInputDialog(
                this,
                "Ingrese el nombre o ID de la tarea a borrar:"
            );
            if (idTarea != null && !idTarea.trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Tarea '" + idTarea + "' borrada (simulacion)."
                );
            }
        });

        // BOTON RECORDATORIO
        addRecordatorio.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                this,
                "Configurando Recordatorio"
            );
        });

        // BOTON CAMBIAR CUENTA
        cambiarCuenta.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Desea cerrar la sesion actual y cambiar de cuenta?",
                "Cambiar Cuenta",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                System.out.println("Cambiando de cuenta");
            }
        });

        // BOTON CERRAR SESION
        cerrarSesion.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Esta seguro que desea salir?",
                "Cerrar Sesion",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
            }
        });
    }
}