import java.io.*;
import java.util.ArrayList;

public class usuario implements Serializable{
    private int id;
    private String nombre;
    private String contrasena;

    //Lista de todos los usuarios registrados 
    private static ArrayList<usuario> usuarios = new ArrayList<>();
    private static int contador = 1;

    //El id se asignara automaticamente
    public usuario(String nombre, String contrasena) {
        this.id = contador;
        contador++;
        this.nombre = nombre;
        this.contrasena = contrasena;
    }

    //Getters
    public int getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public String getContrasena() {
        return contrasena;
    }
    
    public static ArrayList <usuario> 	getListaUsuarios(){
    		return usuarios; 
    }
    //Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    //Se define que tendra el password, como minimo 6 caracteres, con 1 letra y 1 digito
    public boolean validarContra() {
        if (contrasena == null || contrasena.length() < 6) {
            return false;
        }
        boolean hayLetra = false;
        boolean hayDigito = false;
        for (int i = 0; i < contrasena.length(); i++) {
            char c = contrasena.charAt(i);
            if (Character.isLetter(c)) {
                hayLetra = true;
            }
            if (Character.isDigit(c)) {
                hayDigito = true;
            }
        }
        return hayLetra && hayDigito;
    }

    //Se tiene que ver si existe un usuario con ese nombre
    public static boolean existeNombre(String nombre) {
        for (usuario u : usuarios) {
            if (u.getNombre().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    //Registro del usuario cuando cumple todo
    public static boolean registrar(usuario usuario) {
        if (!usuario.validarContra()) {
            return false;
        }
        if (existeNombre(usuario.getNombre())) {
            return false;
        }
        usuarios.add(usuario);
        return true;
    }

    public String toString() {
        return "Usuario [id=" + id + ", nombre=" + nombre + "]";
    }
}