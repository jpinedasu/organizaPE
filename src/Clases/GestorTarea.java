package Clases;

import java.io.*;
import java.util.*;

import BDatos.ConectarBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import DAO.TareaDAO;

public class GestorTarea {
    private HashMap<Integer, Tarea> tareas;
    // Archivo donde se guardan las tareas

    private TareaDAO tareaDAO = new TareaDAO();

    // Constructor
    public GestorTarea() {
        tareas = new HashMap<>();
    }

    // Guarda los cambios de una tarea en la BD
    public void guardarTarea(Tarea tarea) throws SQLException {

        if (tarea != null) {
            boolean actualizado = tareaDAO.actualizar(tarea);

            if (!actualizado) {
                throw new SQLException("No se encontró la tarea en Supabase.");
            }
        }
    }

    // Agrega una nueva tarea
    public void agregarTarea(Tarea tarea) throws SQLException{
        if (tarea == null) {
            return;
        }

        tareaDAO.insertar(tarea);
        tareas.put(tarea.getId(), tarea);
    }

    // Elimina una tarea mediante su ID
    public void eliminarTarea(int id) throws SQLException{
        if (tareaDAO.eliminar(id)) {
        tareas.remove(id);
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

    for (Tarea tarea : tareas.values()) {
        tarea.actualizar();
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
        Usuario duenio) 
        {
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
    public void guardarTareas() throws SQLException{

        for (Tarea tarea : tareas.values()) {
        tareaDAO.insertar(tarea);
        }
    }

    // Carga las tareas guardadas
    @SuppressWarnings("unchecked")
    
    public void cargarTareas() throws SQLException {

    tareas.clear();

    Usuario usuario = Usuario.getActual();

    if (usuario == null) {
        return;
    }

    ArrayList<Tarea> tareasBD =
        tareaDAO.listarPorUsuario(usuario.getId());

    for (Tarea tarea : tareasBD) {
        tareas.put(tarea.getId(), tarea);
    }
    }
}