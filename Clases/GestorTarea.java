import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
public class GestorTarea {
    private HashMap<Integer, Tarea> tareas;
    public GestorTarea() {
        tareas = new HashMap<>();
    }
    public void agregarTarea(Tarea tarea) {
        tareas.put(tarea.getId(), tarea);
    }
    public void eliminarTarea(int id) {
        tareas.remove(id);
    }
    public void mostrarPendientes() {
        for (Tarea tarea : tareas.values()) {
            if (tarea.getEst() == Estado.NO_COMPLETADO) {
                System.out.println(tarea.getTitulo());
            }
        }
    }
    public void mostrarPasadas() {
        for (Tarea tarea : tareas.values()) {
            if (tarea.getEst() == Estado.PASADO) {
                System.out.println(tarea.getTitulo());
            }
        }
    }
    public void mostrarCompletadas() {
        for (Tarea tarea : tareas.values()) {
            if (tarea.getEst() == Estado.COMPLETADO) {
                System.out.println(tarea.getTitulo());
            }
        }
    }
    public void mostrarDatosdeCadaTarea() {
        for (Tarea tarea : tareas.values()) {
            System.out.println("ID: " + tarea.getId());
            System.out.println("Titulo: " + tarea.getTitulo());
        }
    }
    //Separaramos tareas por curso
    public void separarPorCurso() {
        HashMap<String, ArrayList<Tarea>> agrupadas = new HashMap<>();
        for (Tarea tarea : tareas.values()) {
            String nombreCurso = tarea.getCurso().getMateria();
            agrupadas.putIfAbsent(nombreCurso, new ArrayList<>());
            agrupadas.get(nombreCurso).add(tarea);
        }
        //Mostramos la agrupación
        for (String curso : agrupadas.keySet()) {
            System.out.println("Curso: " + curso);
            for (Tarea tarea : agrupadas.get(curso)) {
                System.out.println("- " + tarea.getTitulo());
            }
        }
    }
}
