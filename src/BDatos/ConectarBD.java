package BDatos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectarBD {

    public static Connection getConnection() throws SQLException {
        String host = "aws-0-us-west-2.pooler.supabase.com";
        String puerto = "6543";
        String basedatos ="postgres";
        String usuario = "postgres.ohzdoyncolodzkatmgon";
        String password = "DSOOproyecto";

        String ruta = "jdbc:postgresql://" + host + ":" + puerto + "/"
                + basedatos + "?sslmode=require";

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
        try (Connection conect = getConnection()) {
            System.out.println("Conexión creada :)");
        } catch (SQLException e) {
            System.out.println("Error de conexión a BD: " + e.getMessage());
        }
    }
}
