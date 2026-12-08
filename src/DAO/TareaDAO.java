package DAO;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

import Clases.*;
import BDatos.ConectarBD;

public class TareaDAO {
    // Tarea junto con los datos de su usuario y su curso

    private static final String SELECT_TAREAS = """
        SELECT t.id, t.titulo, t.descripcion, t.fecha_inicio, t.fecha_final,
               t.prioridad, t.tipo, t.estado, t.usuario_id, t.curso_id,
               u.nombre AS usuario_nombre,
               c.materia, c.dia, c.creditos
        FROM tareas t
        LEFT JOIN usuario u ON u.id = t.usuario_id
        LEFT JOIN curso c ON c.id = t.curso_id
    """;

    

    //CREATE



    // Registrar tarea nueva
    public void insertar(Tarea tarea) throws SQLException {

        String sql = """
            INSERT INTO tareas (titulo, descripcion, fecha_inicio, fecha_final,
                                prioridad, tipo, estado, usuario_id, curso_id)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            RETURNING id
        """;

        try (Connection cn = ConectarBD.getConnection()) {

            Integer cursoId = obtenerIdCurso(cn, tarea);

            try (PreparedStatement ps = cn.prepareStatement(sql)) {

                asignarDatos(ps, tarea, cursoId);

                // Recuperar el ID generado por PostgreSQL
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        tarea.setId(rs.getInt("id"));
                    }
                }
            }
        }
    }


    
    //READ 



    // Listar las tareas de un usuario
    public ArrayList<Tarea> listarPorUsuario(int usuarioId)
            throws SQLException {

        String sql = SELECT_TAREAS + """
            WHERE t.usuario_id = ?
            ORDER BY t.fecha_final
        """;

        ArrayList<Tarea> tareas = new ArrayList<>();

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, usuarioId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    tareas.add(armarTarea(rs));
                }
            }
        }

        return tareas;
    }



    
    //UPDATE 




    // Modificar una tarea
    public boolean actualizar(Tarea tarea) throws SQLException {

        String sql = """
            UPDATE tareas
            SET titulo = ?, descripcion = ?, fecha_inicio = ?, fecha_final = ?,
                prioridad = ?, tipo = ?, estado = ?, usuario_id = ?, curso_id = ?
            WHERE id = ?
        """;

        try (Connection cn = ConectarBD.getConnection()) {

            Integer cursoId = obtenerIdCurso(cn, tarea);

            try (PreparedStatement ps = cn.prepareStatement(sql)) {

                asignarDatos(ps, tarea, cursoId);
                ps.setInt(10, tarea.getId());

                //Saber si se modifico algo
                return ps.executeUpdate() > 0;
            }
        }
    }



    
    //DELETE 





    // Eliminar una tarea
    public boolean eliminar(int id) throws SQLException {

        String sql = """
            DELETE FROM tareas
            WHERE id = ?
        """;

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }




    // Listar todas las tareas
    public ArrayList<Tarea> listar() throws SQLException {

        String sql = SELECT_TAREAS + """
            ORDER BY t.fecha_final
        """;

        ArrayList<Tarea> tareas = new ArrayList<>();

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                tareas.add(armarTarea(rs));
            }
        }

        return tareas;
    }


    // Buscar una tarea por su ID
    public Tarea buscarPorId(int id) throws SQLException {

        String sql = SELECT_TAREAS + """
            WHERE t.id = ?
        """;

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return armarTarea(rs);
                }
            }
        }

        return null;
    }

    // Llenar los parametros para INSERT y el UPDATE
    private void asignarDatos(PreparedStatement ps, Tarea tarea, Integer cursoId)
            throws SQLException {

        ps.setString(1, tarea.getTitulo());
        ps.setString(2, tarea.getDescripcion());
        ps.setTimestamp(3, aTimestamp(tarea.getFechaInicio()));
        ps.setTimestamp(4, aTimestamp(tarea.getFechaFinal()));
        ps.setString(5, tarea.getPrioridad() == null
                ? null : tarea.getPrioridad().name());
        ps.setString(6, tarea.getCategoria() == null
                ? null : tarea.getCategoria().getTipo());
        ps.setString(7, tarea.getEst().name());

        if (tarea.getPersona() == null) {
            ps.setNull(8, Types.BIGINT);
        } else {
            ps.setInt(8, tarea.getPersona().getId());
        }

        if (cursoId == null) {
            ps.setNull(9, Types.BIGINT);
        } else {
            ps.setInt(9, cursoId);
        }
    }

    // Obtener el ID del curso de la tarea 
    private Integer obtenerIdCurso(Connection cn, Tarea tarea)
            throws SQLException {

        if (tarea.getCategoria() == null
                || tarea.getCategoria().getMateria() == null) {
            return null;
        }

        Curso curso = tarea.getCategoria().getMateria();

        // El curso ya viene de la BD
        if (curso.getId() > 0) {
            return curso.getId();
        }

        String buscar = """
            SELECT id FROM curso
            WHERE LOWER(materia) = LOWER(?)
            LIMIT 1
        """;

        try (PreparedStatement ps = cn.prepareStatement(buscar)) {

            ps.setString(1, curso.getMateria());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    curso.setId(rs.getInt("id"));
                    return curso.getId();
                }
            }
        }

        String insertar = """
            INSERT INTO curso (materia, dia, creditos)
            VALUES (?, ?, ?)
            RETURNING id
        """;

        try (PreparedStatement ps = cn.prepareStatement(insertar)) {

            ps.setString(1, curso.getMateria());
            // La columna dia es obligatoria en la tabla
            ps.setString(2, curso.getDia() == null ? "Sin definir" : curso.getDia());
            ps.setInt(3, curso.getCreditos());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    curso.setId(rs.getInt("id"));
                }
            }
        }

        return curso.getId();
    }

    // Convertir una fila de la consulta en un objeto Tarea
    private Tarea armarTarea(ResultSet rs) throws SQLException {

        Usuario persona = null;
        int usuarioId = rs.getInt("usuario_id");
        if (!rs.wasNull()) {
            persona = new Usuario(
                usuarioId,
                rs.getString("usuario_nombre"),
                null
            );
        }

        Curso curso = null;
        int cursoId = rs.getInt("curso_id");
        if (!rs.wasNull()) {
            curso = new Curso(
                cursoId,
                rs.getString("materia"),
                rs.getString("dia"),
                rs.getInt("creditos")
            );
        }

        Categoria categoria = new Categoria(rs.getString("tipo"), curso);

        LocalDateTime inicio = rs.getTimestamp("fecha_inicio").toLocalDateTime();
        Fecha_Inicio fechaInicio = new Fecha_Inicio(
            inicio.getYear(), inicio.getMonthValue(), inicio.getDayOfMonth(),
            inicio.getHour(), inicio.getMinute(), inicio.getSecond()
        );

        Fecha_Final fechaFinal = null;
        Timestamp tsFinal = rs.getTimestamp("fecha_final");
        if (tsFinal != null) {
            LocalDateTime fin = tsFinal.toLocalDateTime();
            fechaFinal = new Fecha_Final(
                fin.getYear(), fin.getMonthValue(), fin.getDayOfMonth(),
                fin.getHour(), fin.getMinute(), fin.getSecond()
            );
        }

        String textoPrioridad = rs.getString("prioridad");
        Prioridad prioridad = textoPrioridad == null
                ? null : Prioridad.valueOf(textoPrioridad);

        Estado estado = Estado.valueOf(rs.getString("estado"));

        return new Tarea(
            rs.getInt("id"),
            rs.getString("titulo"),
            rs.getString("descripcion"),
            persona,
            categoria,
            fechaInicio,
            fechaFinal,
            prioridad,
            estado
        );
    }

    // Convertir una fecha del proyecto a Timestamp para guardarla en la BD
    private Timestamp aTimestamp(Fecha fecha) {
        if (fecha == null) {
            return null;
        }
        return Timestamp.valueOf(fecha.aLocalDateTime());
    }
}
