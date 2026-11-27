import javax.swing.*;

public class Main_Interfaz {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Cargar usuarios registrados
            Usuario.cargarUsuarios();

            // Crear el gestor compartido
            GestorTarea gestor = new GestorTarea();

            // Abrir el menú
            MenuDePendientes menu = new MenuDePendientes(gestor);

            // Abrir el formulario
            JFrame ventana = new JFrame("Nueva tarea");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setSize(1000, 600);
            ventana.setLocationRelativeTo(null);

            PanelTareas panel = new PanelTareas(gestor, menu);

            ventana.add(panel);
            ventana.setVisible(true);
        });
    }
}