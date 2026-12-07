package Clases;

import java.io.*;
import java.util.*; 

public class GestorTarea {
    private HashMap<Integer, Tarea> tareas;
    // Archivo donde se guardan las tareas
    private static final String ARCHIVO = "datos/allTareas.dat";
    // Constructor
    public GestorTarea() {
        tareas = new HashMap<>();
    }

    // Agrega una nueva tarea
    public void agregarTarea(Tarea tarea) {
        if (tarea == null) {
            return;
        }
        tareas.put(tarea.getId(), tarea);
        guardarTareas();
    }

    // Elimina una tarea mediante su ID
    public void eliminarTarea(int id) {
        if (tareas.containsKey(id)) {
            tareas.remove(id);
            guardarTareas();
        }
    }

    // Muestra las tareas pendientes
    public void mostrarPendientes() {
        for (Tarea tarea : tareas.values()) {
            if (tarea.getEst() == Estado.NO_COMPLETADO) {
                System.out.println(tarea.getTitulo());
            }
        }
    }

    // Muestra las tareas vencidas
    public void mostrarPasadas() {
        for (Tarea tarea : tareas.values()) {
            if (tarea.getEst() == Estado.PASADO) {
                System.out.println(tarea.getTitulo());
            }
        }
    }

    // Muestra las tareas completadas
    public void mostrarCompletadas() {
        for (Tarea tarea : tareas.values()) {
            if (tarea.getEst() == Estado.COMPLETADO) {
                System.out.println(tarea.getTitulo());
            }
        }
    }

    // Muestra los datos de cada tarea
    public void mostrarDatosdeCadaTarea() {
        for (Tarea tarea : tareas.values()) {
            System.out.println("ID: " + tarea.getId());
            System.out.println("Titulo: " + tarea.getTitulo());
            System.out.println("Descripcion: " + tarea.getDescripcion());
            System.out.println("Prioridad: " + tarea.getPrioridad());
            System.out.println("Estado: " + tarea.getEst());
        }
    }

    // Agrupa las tareas por curso
    public void separarPorCurso() {
        HashMap<String, ArrayList<Tarea>> agrupadas = new HashMap<>();
        for (Tarea tarea : tareas.values()) {
            String nombreCurso = tarea.getCurso().getMateria();
            agrupadas.putIfAbsent(
                nombreCurso,
                new ArrayList<>()
            );
            agrupadas.get(nombreCurso).add(tarea);
        }
        for (String curso : agrupadas.keySet()) {
            System.out.println("Curso: " + curso);
            for (Tarea tarea : agrupadas.get(curso)) {
                System.out.println("- " + tarea.getTitulo());
            }
        }
    }
    // Busca una tarea mediante su ID
    public Tarea buscarTarea(int id) {
        return tareas.get(id);
    }

    // Actualiza los estados y prioridades
    public void actualizarTareas() {
        boolean huboCambios = false;
        for (Tarea tarea : tareas.values()) {
            Estado estadoAnterior = tarea.getEst();
            Prioridad prioridadAnterior = tarea.getPrioridad();
            tarea.actualizar();
            if (estadoAnterior != tarea.getEst()
                    || prioridadAnterior != tarea.getPrioridad()) {

                huboCambios = true;
            }
        }
        if (huboCambios) {
            guardarTareas();
        }
    }
    // Filtra por estado y curso
    public ArrayList<Tarea> filtrar(
        Estado estado,
        String nombreCurso
    ) {
        return filtrar(estado, nombreCurso, null);
    }
    // Filtra por estado, curso y usuario
    public ArrayList<Tarea> filtrar(
        Estado estado,
        String nombreCurso,
        Usuario duenio
    ) {

        ArrayList<Tarea> resultado = new ArrayList<>();
        for (Tarea tarea : tareas.values()) {
            boolean mismoEstado =
                tarea.getEst() == estado;
            boolean mismoCurso =
                nombreCurso == null ||
                tarea.getCurso().getMateria().equalsIgnoreCase(nombreCurso);
            boolean mismoDuenio =
                duenio == null ||
                (tarea.getPersona() != null &&
                 tarea.getPersona().getId() == duenio.getId());
            if (mismoEstado && mismoCurso && mismoDuenio) {
                resultado.add(tarea);
            }
        }

        // Ordena las tareas por fecha de vencimiento
        Collections.sort(resultado, new Comparator<Tarea>() {
            @Override
            public int compare(Tarea a, Tarea b) {

                return a.getFechaFinal()
                    .aLocalDateTime()
                    .compareTo(
                        b.getFechaFinal().aLocalDateTime()
                    );
            }
        });
        return resultado;
    }

    // Guarda todas las tareas
    public void guardarTareas() {
        new File("datos").mkdirs();
        try (
            ObjectOutputStream salida =
                new ObjectOutputStream(
                    new FileOutputStream(ARCHIVO)
                )
        ) {
            salida.writeObject(tareas);
        } catch (IOException e) {
            System.out.println(
                "Error al guardar tareas: " + e.getMessage()
            );
        }
    }

    // Carga las tareas guardadas
    @SuppressWarnings("unchecked")
    public void cargarTareas() {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists() || archivo.length() == 0) {
            return;
        }
        try (
            ObjectInputStream entrada =
                new ObjectInputStream(
                    new FileInputStream(archivo)
                )
        ) {
            tareas = (HashMap<Integer, Tarea>) entrada.readObject();
            int mayorId = 0;
            for (int id : tareas.keySet()) {

                if (id > mayorId) {
                    mayorId = id;
                }
            }
            Tarea.setContador(mayorId + 1);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(
                "Error al cargar tareas: " + e.getMessage()
            );
        }
    }
}