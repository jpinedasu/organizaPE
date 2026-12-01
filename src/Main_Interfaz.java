import javax.swing.*;
public class Main_Interfaz {
    // Gestor compartido durante la sesión del usuario
    private static GestorTarea gestor;
    // Abre la aplicación principal
    public static void abrirApp() {
        // Crear el gestor y recuperar las tareas guardadas
        gestor = new GestorTarea();
        gestor.cargarTareas();
        // Abrir el menú principal
        new MenuDeOpciones(gestor);
    }

    // Punto de entrada del programa
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Cargar los usuarios registrados
            Usuario.cargarUsuarios();
            // Mostrar la página de inicio
            new pagInicio();
        });
    }
}