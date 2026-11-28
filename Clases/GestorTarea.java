import java.io.*;
import java.util.*;
public class GestorTarea {
    private HashMap<Integer, Tarea> tareas;
    public GestorTarea() {
        tareas = new HashMap<>();
    }
    //Al agregar o eliminar, se guardan las tareas en el archivo
    public void agregarTarea(Tarea tarea) {
        tareas.put(tarea.getId(), tarea);
        guardarTareas();
    }
    public void eliminarTarea(int id) {
        tareas.remove(id);
        guardarTareas();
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

    //Busca una tarea por su id (devuelve null si no existe)
    public Tarea buscarTarea(int id) {
        return tareas.get(id);
    }

    //Recalcula estado y prioridad de todas las tareas (por ejemplo, para detectar las vencidas)
    public void actualizarTareas() {
        for (Tarea tarea : tareas.values()) {
            tarea.actualizar();
        }
    }

    //Filtra por estado y curso (curso null = todos los cursos), de todos los usuarios
    public ArrayList<Tarea> filtrar(Estado estado, String nombreCurso) {
        return filtrar(estado, nombreCurso, null);
    }

    //Filtra por estado, curso y dueño
    //Quedan ordenadas por fecha final (las que vencen antes, primero)
    public ArrayList<Tarea> filtrar(Estado estado, String nombreCurso, Usuario duenio) {
        ArrayList<Tarea> resultado = new ArrayList<>();
        for (Tarea tarea : tareas.values()) {
            boolean mismoEstado = tarea.getEst() == estado;
            boolean mismoCurso = nombreCurso == null || tarea.getCurso().getMateria().equals(nombreCurso);
            //Se compara por id porque al cargar del archivo el objeto Usuario es una copia
            boolean mismoDuenio = duenio == null || tarea.getPersona().getId() == duenio.getId();
            if (mismoEstado && mismoCurso && mismoDuenio) {
                resultado.add(tarea);
            }
        }
        Collections.sort(resultado, new Comparator<Tarea>() {
            public int compare(Tarea a, Tarea b) {
                return a.getFechaFinal().aLocalDateTime().compareTo(b.getFechaFinal().aLocalDateTime());
            }
        });
        return resultado;
    }

    //Guarda todas las tareas en un archivo de objetos
    public void guardarTareas() {
        new File("src").mkdirs(); //crea la carpeta si no existe
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream("src/info_Tareas.dat"))) {
            salida.writeObject(tareas);
        } catch (IOException e) {
            System.out.println("Error al guardar tareas: " + e.getMessage());
        }
    }

    //Carga las tareas guardadas
    @SuppressWarnings("unchecked")
    public void cargarTareas() {
        File archivo = new File("src/info_Tareas.dat");
        if (!archivo.exists()) {
            return;
        }
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo))) {
            tareas = (HashMap<Integer, Tarea>) entrada.readObject();
            int mayorId = 0;
            for (int id : tareas.keySet()) {
                if (id > mayorId) {
                    mayorId = id;
                }
            }
            Tarea.setContador(mayorId + 1);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar tareas: " + e.getMessage());
        }
    }
}
