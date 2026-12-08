package Clases;

import java.io.Serializable;

public class Tarea implements Serializable {
    private int id;                    //Automatico
    private String titulo;             //Usuario
    private String descripcion;        //Usuario
    private Usuario persona;
    private Categoria categoria;
    private Fecha_Inicio fechaInicio;  //Automatico (momento en que se crea)
    private Fecha_Final fechaFinal;    //Usuario
    private Prioridad prioridad;       //Lo actualiza el sistema
    private Estado est;                //Se coloca por defecto

    private static int contador = 1;

    //Constructor
    public Tarea(String titulo, String descripcion, Usuario persona, Categoria categoria, Fecha_Final fechaFinal) {
        this.id = contador;
        contador++;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.persona = persona;
        this.categoria = categoria;
        this.fechaInicio = new Fecha_Inicio();
        this.fechaFinal = fechaFinal;
        this.est = Estado.NO_COMPLETADO;
        this.prioridad = Prioridad.establecerPrioridad(fechaInicio, fechaFinal);
    }

    //Constructor sobrecargado que no cuenta con descripcion
    public Tarea(String titulo, Usuario persona, Categoria categoria, Fecha_Final fechaFinal) {
        this(titulo, "", persona, categoria, fechaFinal);
    }

    //Constructor que arma una tarea con los datos que vienen de la BD (no usa el contador)
    public Tarea(int id, String titulo, String descripcion, Usuario persona, Categoria categoria,
                 Fecha_Inicio fechaInicio, Fecha_Final fechaFinal, Prioridad prioridad, Estado est) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.persona = persona;
        this.categoria = categoria;
        this.fechaInicio = fechaInicio;
        this.fechaFinal = fechaFinal;
        this.prioridad = prioridad;
        this.est = est;
    }

    //Se usa al cargar tareas del archivo, para que los nuevos ids continuen la numeracion
    public static void setContador(int valor) {
        contador = valor;
    }

    //Guarda el id que genera la BD
    public void setId(int id) {
        this.id = id;
    }

    //Getters
    public int getId() {
        return id;
    }
    public String getTitulo() {
        return titulo;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public Usuario getPersona() {
        return persona;
    }
    public Categoria getCategoria() {
        return categoria;
    }
    public Fecha_Inicio getFechaInicio() {
        return fechaInicio;
    }
    public Fecha_Final getFechaFinal() {
        return fechaFinal;
    }
    public Prioridad getPrioridad() {
        return prioridad;
    }
    public Estado getEst() {
        return est;
    }
    //El curso se obtiene a traves de la categoria (lo usa GestorTarea)
    public Curso getCurso() {
        return categoria.getMateria();
    }

    //Setters - editan la tarea
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    public void setFechaFinal(Fecha_Final fechaFinal) {
        this.fechaFinal = fechaFinal;
        actualizar();
    }

    //Marca la tarea como completada
    public void marcarCompletada() {
        this.est = Estado.COMPLETADO;
    }

    public void setEstado(Estado estado) {
    this.est = estado;
    }

    public boolean estaCompletada() {
        return est == Estado.COMPLETADO;
    }

    //El sistema recalcula estado y prioridad (new Fecha_Inicio() es la fecha de ahora)
    public void actualizar() {
        this.est = Estado.establecerEstado(est, fechaFinal);
        this.prioridad = Prioridad.establecerPrioridad(new Fecha_Inicio(), fechaFinal);
    }

    //Texto corto para mostrar la tarea en las listas: [PRIORIDAD] CURSO: descripcion - vence dd/mm/aaaa
    public String resumen() {
        String fecha = String.format("%02d/%02d/%04d", fechaFinal.getDia(), fechaFinal.getMes(), fechaFinal.getAno());
        //En el formulario el titulo es el curso, asi que se muestra la descripcion
        String detalle = descripcion.isEmpty() ? titulo : descripcion;
        return "[" + prioridad + "] " + getCurso().getMateria() + ": " + detalle + " - vence " + fecha;
    }

    public String toString() {
        return titulo + ": " + descripcion + " (" + prioridad + ", " + est + ")";
    }
}
