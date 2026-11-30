import javax.swing.*;

public class Main_Interfaz {
    // Gestor compartido durante la sesion del usuario
    private static GestorTarea gestor;
    // Abre la aplicacion principal
    public static void abrirApp() {
        // Crear el gestor y recuperar las tareas guardadas
        gestor = new GestorTarea();
        gestor.cargarTareas();
        // Crear el menu de pendientes utilizando el mismo gestor
        MenuDePendientes menu = new MenuDePendientes(gestor);
        // Crear la ventana para registrar nuevas tareas
        JFrame ventana = new JFrame("OrganizaPE - Nueva tarea");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(1000, 600);
        ventana.setLocationRelativeTo(null);
        // Compartir el gestor con el formulario
        PanelTareas panel = new PanelTareas(gestor, menu);

        ventana.add(panel);
        ventana.setVisible(true);
    }

    // Punto de entrada del programa
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Cargar los usuarios registrados
            Usuario.cargarUsuarios();
            // Mostrar la pagina de inicio
            new pagInicio();
        });
    }
}