
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Clases.Curso;
import BDatos.ConectarBD;

public class CursoDAO {

    // Registrar curso nuevo
    public void insertar(Curso curso) throws SQLException {

        String sql = """
            INSERT INTO curso (materia, dia, creditos)
            VALUES (?, ?, ?)
            RETURNING id
        """;

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, curso.getMateria());
            ps.setString(2, curso.getDia());
            ps.setInt(3, curso.getCreditos());

            // Recuperar el ID generado por PostgreSQL
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    curso.setId(rs.getInt("id"));
                }
            }
        }
    }

    // Listar cursos
    public ArrayList<Curso> listar() throws SQLException {

        String sql = """
            SELECT * FROM curso
            ORDER BY materia
        """;

        ArrayList<Curso> cursos = new ArrayList<>();

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Curso curso = new Curso(
                    rs.getInt("id"),
                    rs.getString("materia"),
                    rs.getString("dia"),
                    rs.getInt("creditos")
                );

                cursos.add(curso);
            }
        }

        return cursos;
    }

    // Ver si un curso ya existe
    public boolean buscarPorMateria(String materia)
            throws SQLException {

        String sql = """
            SELECT 1 FROM curso
            WHERE materia = ?
            LIMIT 1
        """;

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, materia);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Modificar un curso
    public boolean actualizar(Curso curso) throws SQLException {

        String sql = """
            UPDATE curso
            SET materia = ?, dia = ?, creditos = ?
            WHERE id = ?
        """;

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, curso.getMateria());
            ps.setString(2, curso.getDia());
            ps.setInt(3, curso.getCreditos());
            ps.setInt(4, curso.getId());

            //Saber si se modifico algo
            return ps.executeUpdate() > 0;
        }
    }

    // Eliminar un curso
    public boolean eliminar(int id) throws SQLException {

        String sql = """
            DELETE FROM curso
            WHERE id = ?
        """;

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}
