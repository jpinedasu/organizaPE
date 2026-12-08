package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Clases.Usuario;
import BDatos.ConectarBD;

public class UsuarioDAO {

    // Registrar usuario nuevo
    public void insertar(Usuario usuario) throws SQLException {

        String sql = """
            INSERT INTO usuario (nombre, contrasena)
            VALUES (?, ?)
            RETURNING id
        """;

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getContrasena());

            // Recuperar el ID generado por PostgreSQL
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usuario.setId(rs.getInt("id"));
                }
            }
        }
    }

    // Listar usuarios
    public ArrayList<Usuario> listar() throws SQLException {

        String sql = """
            SELECT id, nombre, contrasena FROM usuario
            ORDER BY nombre
        """;

        ArrayList<Usuario> usuarios = new ArrayList<>();

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Usuario usuario = new Usuario(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("contrasena")
                );

                usuarios.add(usuario);
            }
        }

        return usuarios;
    }

    // Ver si un nombre de usuario ya existe
    public boolean existeNombre(String nombre) throws SQLException {

        String sql = """
            SELECT 1 FROM usuario
            WHERE LOWER(nombre) = LOWER(?)
            LIMIT 1
        """;

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, nombre);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Buscar un usuario por su nombre (null si no existe)
    public Usuario buscarPorNombre(String nombre) throws SQLException {

        String sql = """
            SELECT id, nombre, contrasena FROM usuario
            WHERE LOWER(nombre) = LOWER(?)
            LIMIT 1
        """;

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, nombre);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("contrasena")
                    );
                }
            }
        }

        return null;
    }

    // Modificar un usuario
    public boolean actualizar(Usuario usuario) throws SQLException {

        String sql = """
            UPDATE usuario
            SET nombre = ?, contrasena = ?
            WHERE id = ?
        """;

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getContrasena());
            ps.setInt(3, usuario.getId());

            //Saber si se modifico algo
            return ps.executeUpdate() > 0;
        }
    }

    // Eliminar un usuario
    public boolean eliminar(int id) throws SQLException {

        String sql = """
            DELETE FROM usuario
            WHERE id = ?
        """;

        try (Connection cn = ConectarBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}
