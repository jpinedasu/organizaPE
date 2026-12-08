package interfaces;

import Clases.*;
import java.sql.SQLException;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Component;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class MenuDeOpciones extends JFrame {

    JButton addTarea = new JButton("Nueva Tarea");
    JButton verTareas = new JButton("Ver tareas");
    JButton borrarTarea = new JButton("Borrar Tarea");
    JButton addRecordatorio = new JButton("Recordatorio");
    JButton personalizar = new JButton("Personalizar");
    JButton cambiarCuenta = new JButton("Cambiar de Cuenta");
    JButton cerrarSesion = new JButton("Cerrar Sesion");

    JPanel panelContenedor = new JPanel();
    JLabel tituloMenu = new JLabel("OrganizaPE", SwingConstants.CENTER);


    // Zona derecha: tareas que faltan por completar (un cuadro por tarea)
    PanelPendientes panelPendientes = new PanelPendientes();

    // Gestor compartido por todas las ventanas
    private GestorTarea gestor;

    // Referencia a la ventana de pendientes
    private MenuDePendientes ventanaPendientes;

    JButton[] botones = {
        addTarea,
        verTareas,
        borrarTarea,
        addRecordatorio,
        personalizar,
        cambiarCuenta,
        cerrarSesion
    };

    public MenuDeOpciones(GestorTarea gestor) {

        this.gestor = gestor;

        if (Usuario.getActual() != null) {
            setTitle("Menu de Opciones - " + Usuario.getActual().getNombre());
        } else {
            setTitle("Menu de Opciones");
        }
        setSize(800, 600);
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

        refrescarPendientes();
        TemaVisual.aplicar(this);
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

        tituloMenu.setFont(new Font("SansSerif", Font.BOLD, 21));
        tituloMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelContenedor.add(tituloMenu);
        panelContenedor.add(Box.createVerticalStrut(24));

        panelContenedor.add(addTarea);
        panelContenedor.add(Box.createVerticalStrut(10));

        panelContenedor.add(verTareas);
        panelContenedor.add(Box.createVerticalStrut(10));

        panelContenedor.add(borrarTarea);
        panelContenedor.add(Box.createVerticalStrut(10));

        panelContenedor.add(addRecordatorio);
        panelContenedor.add(Box.createVerticalStrut(10));

        panelContenedor.add(personalizar);
        panelContenedor.add(Box.createVerticalGlue());

        panelContenedor.add(cambiarCuenta);
        panelContenedor.add(cerrarSesion);

        add(panelContenedor, BorderLayout.WEST);

        // Zona derecha con las tareas pendientes
        add(panelPendientes, BorderLayout.CENTER);
    }

    // Llena la zona derecha con las tareas pendientes del usuario
    public void refrescarPendientes() {

        gestor.actualizarTareas();

        ArrayList<Tarea> pendientes = gestor.filtrar(
            Estado.NO_COMPLETADO,
            null,
            Usuario.getActual()
        );

        panelPendientes.mostrar(pendientes);
    }

    // Configura las acciones de los botones
    public void configurarBotones() {

        // NUEVA TAREA
        addTarea.addActionListener(e -> {

            JFrame ventana = new JFrame("OrganizaPE - Nueva tarea");

            ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            ventana.setSize(1000, 600);
            ventana.setLocationRelativeTo(null);

            // Utiliza el mismo gestor (las ventanas abiertas se actualizan solas)
            PanelTareas panel = new PanelTareas(gestor, ventanaPendientes);

            ventana.add(panel);
            TemaVisual.aplicar(ventana);
            ventana.setVisible(true);
        });

        // VER TAREAS
        verTareas.addActionListener(e -> {

            // Crear la ventana si todavía no existe
            if (ventanaPendientes == null ||
                    !ventanaPendientes.isDisplayable()) {

                ventanaPendientes = new MenuDePendientes(gestor);

            } else {

                // Si ya existe, actualizarla y mostrarla
                ventanaPendientes.refrescar();
                ventanaPendientes.setVisible(true);
                ventanaPendientes.toFront();
            }
        });

        // BORRAR TAREA
        borrarTarea.addActionListener(e -> {

            String nombre = JOptionPane.showInputDialog(
                this,
                "Ingrese el curso o parte de la descripción de la tarea que desea borrar:"
            );

            if (nombre == null || nombre.trim().isEmpty()) {
                return;
            }

            nombre = nombre.trim();

            // Buscar coincidencias entre las tareas del usuario
            ArrayList<Tarea> coincidencias = new ArrayList<>();

            for (Estado estado : Estado.values()) {

                ArrayList<Tarea> tareas = gestor.filtrar(
                    estado,
                    null,
                    Usuario.getActual()
                );

                for (Tarea tarea : tareas) {

                    boolean porTitulo = tarea.getTitulo().equalsIgnoreCase(nombre);
                    boolean porDescripcion = tarea.getDescripcion().toLowerCase().contains(nombre.toLowerCase());

                    if (porTitulo || porDescripcion) {
                        coincidencias.add(tarea);
                    }
                }
            }

            if (coincidencias.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "No se encontró ninguna tarea con ese nombre."
                );

                return;
            }

            // Si hay varias tareas, permitir elegir
            Tarea tareaElegida;

            if (coincidencias.size() == 1) {

                tareaElegida = coincidencias.get(0);

            } else {

                Tarea[] opciones = coincidencias.toArray(new Tarea[0]);

                tareaElegida = (Tarea) JOptionPane.showInputDialog(
                    this,
                    "Hay varias tareas que coinciden. Selecciona una:",
                    "Seleccionar tarea",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
                );

                if (tareaElegida == null) {
                    return;
                }
            }

            int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Desea eliminar esta tarea?\n"
                    + tareaElegida.getTitulo()
                    + "\n"
                    + tareaElegida.getDescripcion(),
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
            );

            if (confirmacion == JOptionPane.YES_OPTION) {

                // eliminarTarea ya guarda los cambios en el archivo
                try {

                gestor.eliminarTarea(tareaElegida.getId());

                Main_Interfaz.refrescarVentanas();

                JOptionPane.showMessageDialog(
                    this,
                    "Tarea eliminada correctamente."
                );

                } catch (SQLException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "No se pudo eliminar la tarea:\n" + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }

                // Actualizar todas las ventanas abiertas
                Main_Interfaz.refrescarVentanas();

                JOptionPane.showMessageDialog(
                    this,
                    "Tarea eliminada correctamente."
                );
            }
        });

        // RECORDATORIO
        addRecordatorio.addActionListener(e -> {

            // Solo las tareas pendientes del usuario actual
            gestor.actualizarTareas();

            ArrayList<Tarea> tareasUsuario = gestor.filtrar(
                Estado.NO_COMPLETADO,
                null,
                Usuario.getActual()
            );

            // Comprobar los recordatorios
            ArrayList<String> avisos = new ArrayList<>();

            for (Tarea tarea : tareasUsuario) {

                Recordatorio recordatorio = new Recordatorio(
                    tarea.getFechaFinal(),
                    tarea.getPrioridad()
                );

                if (recordatorio.faltan12Horas()) {

                    avisos.add(
                        "¡Faltan menos de 12 horas!\n"
                        + tarea.getTitulo()
                        + " - " + tarea.getDescripcion()
                    );

                } else if (recordatorio.falta321Dia()) {

                    avisos.add(
                        "¡Tu tarea está próxima a vencer!\n"
                        + tarea.getTitulo()
                        + " - " + tarea.getDescripcion()
                    );
                }
            }

            // Mostrar los resultados
            if (avisos.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "No tienes recordatorios pendientes."
                );

            } else {

                String mensaje = String.join("\n\n", avisos);

                JOptionPane.showMessageDialog(
                    this,
                    mensaje,
                    "Mis recordatorios",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        // PERSONALIZAR
        personalizar.addActionListener(e -> TemaVisual.mostrarPersonalizacion(this));

        // CAMBIAR CUENTA
        cambiarCuenta.addActionListener(e -> {

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Desea cerrar la sesión actual y cambiar de cuenta?",
                "Cambiar Cuenta",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                // Cerrar la sesión del usuario actual
                Usuario.cerrarSesion();

                // Cerrar TODAS las ventanas de la sesión anterior
                for (Frame f : Frame.getFrames()) {
                    f.dispose();
                }

                // Abrir el inicio de sesión
                new panelIniciarSesion();
            }
        });

        // CERRAR SESION
        cerrarSesion.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro que desea cerrar sesión?",
                "Cerrar Sesión",
                JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                // Cerrar la sesión del usuario actual
                Usuario.cerrarSesion();
                // Cerrar TODAS las ventanas de la sesión anterior
                for (Frame f : Frame.getFrames()) {
                    f.dispose();
                }
                // Volver a la pantalla de inicio
                new pagInicio();
            }
        });
    }
}
