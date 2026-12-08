package BDatos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConectarBD {

    public static Connection getConnection() throws SQLException {
        String host = "aws-0-us-west-2.pooler.supabase.com";
        String puerto = "6543";
        String basedatos ="postgres";
        String usuario = "postgres.ohzdoyncolodzkatmgon";
        String password = "DSOOproyecto";

        //prepareThreshold=0 evita errores de prepared statements con el pooler de Supabase
        String ruta = "jdbc:postgresql://" + host + ":" + puerto + "/"
                + basedatos + "?sslmode=require&prepareThreshold=0";

        return DriverManager.getConnection(ruta, usuario, password);
    }

    public Connection setConexion() {
        try {
            Connection conectar = getConnection();
            System.out.println("Conexión creada :)");
            return conectar;
        } catch (SQLException e) {
            System.out.println("Error de conexión a la BD: " + e.getMessage());
            return null;
        }
    }

   public static void main(String[] args) {

    String sql = """
        SELECT
            current_database() AS bd,
            current_user AS usuario,
            (SELECT COUNT(*) FROM public.usuario) AS usuarios,
            (SELECT COUNT(*) FROM public.curso) AS cursos,
            (SELECT COUNT(*) FROM public.tareas) AS tareas
    """;

    try (Connection cn = getConnection();
         PreparedStatement ps = cn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {

            System.out.println("CONEXION EXITOSA CON SUPABASE :)");

            System.out.println("Base de datos: " + rs.getString("bd"));
            System.out.println("Usuario BD: " + rs.getString("usuario"));

            System.out.println("Usuarios registrados: "
                    + rs.getInt("usuarios"));

            System.out.println("Cursos registrados: "
                    + rs.getInt("cursos"));

            System.out.println("Tareas registradas: "
                    + rs.getInt("tareas"));
                    
            System.out.println("TODAS LAS CONSULTAS FUNCIONAN");
        }

    } catch (SQLException e) {
        System.out.println("ERROR DE CONEXION O CONSULTA");
        e.printStackTrace();
    }
}
}
