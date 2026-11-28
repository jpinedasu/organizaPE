import javax.swing.*;

public class Main_Interfaz {

    //Abre la aplicacion principal
    public static void abrirApp() {
        //Gestor compartido: carga las tareas guardadas
        GestorTarea gestor = new GestorTarea();
        gestor.cargarTareas();

        MenuDePendientes menu = new MenuDePendientes(gestor);

        JFrame ventana = new JFrame("Nueva tarea");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(1000, 600);
        ventana.setLocationRelativeTo(null);
        ventana.add(new PanelTareas(gestor, menu));
        ventana.setVisible(true);
    }

    //El programa empieza en la pagina de inicio
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Usuario.cargarUsuarios();
            new pagInicio();
        });
    }
}
