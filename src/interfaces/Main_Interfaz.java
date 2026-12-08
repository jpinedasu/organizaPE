package interfaces;

import Clases.*;
import java.sql.SQLException;
import javax.swing.*;
public class Main_Interfaz {
    // Gestor compartido durante la sesión del usuario
    private static GestorTarea gestor;
    // Abre la aplicación principal
    public static void abrirApp() {
        try {
            gestor = new GestorTarea();
            gestor.cargarTareas();

            new MenuDeOpciones(gestor);

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                null,
                "No se pudieron cargar las tareas desde Supabase:\n"
                + ex.getMessage(),
                "Error de conexión",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Actualiza todas las ventanas abiertas que muestran tareas
    public static void refrescarVentanas() {
        for (java.awt.Frame f : java.awt.Frame.getFrames()) {
            if (!f.isDisplayable()) {
                continue;
            }
            if (f instanceof MenuDePendientes) {
                ((MenuDePendientes) f).refrescar();
            }
            if (f instanceof MenuDeOpciones) {
                ((MenuDeOpciones) f).refrescarPendientes();
            }
        }
    }

    // Punto de entrada del programa
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Mostrar la página de inicio
            new pagInicio();
        });
    }
}
