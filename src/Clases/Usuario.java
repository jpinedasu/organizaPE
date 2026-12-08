package Clases;

import java.io.*;
import java.util.ArrayList;

import java.sql.SQLException;
import DAO.UsuarioDAO;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String nombre;
    private String contrasena;
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private static int contador = 1;
    private static Usuario actual = null;

    private static final  UsuarioDAO usuarioDAO = new UsuarioDAO();
    
    private static final String ARCHIVO = "datos/usuarios.dat";
    public Usuario(String nombre, String contrasena) {
        this.id = contador++;
        this.nombre = nombre;
        this.contrasena = contrasena;
    }
    //Constructor que arma un usuario con los datos que vienen de la BD
    public Usuario(int id, String nombre, String contrasena) {
        this.id = id;
        this.nombre = nombre;
        this.contrasena = contrasena;
    }
    public static ArrayList<Usuario> getListaUsuarios() { 
        return usuarios;
    }
    public int getId() {
        return id;
    }
    public String getNombre() { 
        return nombre;
    }
    public String getContrasena() {
        return contrasena;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public boolean validarContra() {
        if (contrasena == null || contrasena.length() < 6) {
            return false;
        }
        boolean hayLetra = false;
        boolean hayDigito = false;
        for (char c : contrasena.toCharArray()) {
            if (Character.isLetter(c)) {
                hayLetra = true;
            }
            if (Character.isDigit(c)) {
                hayDigito = true;
            }
        }
        return hayLetra && hayDigito;
    }

   public static boolean existeNombre(String nombre) throws SQLException {
        return usuarioDAO.existeNombre(nombre);
    }

    public static boolean registrar(Usuario usuario) throws SQLException {

        if (!usuario.validarContra()) {
            return false;
        }
        if (existeNombre(usuario.getNombre())) {
            return false;
        }

        usuarioDAO.insertar(usuario);
        usuarios.add(usuario);
        return true;
    }



    public static boolean iniciarSesion(String nombre, String contrasena) throws SQLException {
        Usuario u = usuarioDAO.buscarPorNombre(nombre);

        if (u != null && u.getContrasena().equals(contrasena) ) {
            actual = u;
            return true;
        }
        return false;

    }
    public static Usuario getActual() {
        return actual;
    }
    public static void cerrarSesion() {
        actual = null;
    }

    public static Usuario buscarUsuario(String nombre) throws SQLException {

        return usuarioDAO.buscarPorNombre(nombre);
    }

    public static void guardarUsuarios() {
        File archivo = new File(ARCHIVO);
        File carpeta = archivo.getParentFile();
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        try (ObjectOutputStream salida =
                new ObjectOutputStream(new FileOutputStream(archivo))) {
            salida.writeObject(usuarios);
            System.out.println("Usuarios guardados correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar usuarios: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void cargarUsuarios() {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            usuarios = new ArrayList<>();
            contador = 1;
            System.out.println("No hay usuarios guardados todavía.");
            return;
        }

        try (ObjectInputStream entrada =
                new ObjectInputStream(new FileInputStream(archivo))) {
            usuarios = (ArrayList<Usuario>) entrada.readObject();
            int mayorId = 0;
            for (Usuario u : usuarios) {
                if (u.getId() > mayorId) {
                    mayorId = u.getId();
                }
            }
            contador = mayorId + 1;
            System.out.println("Usuarios cargados: " + usuarios.size());
        } catch (IOException | ClassNotFoundException e) {
            usuarios = new ArrayList<>();
            contador = 1;
            System.out.println("Error al cargar usuarios: " + e.getMessage());
        }
    }
    @Override
    public String toString() {
        return "Usuario [id=" + id + ", nombre=" + nombre + "]";
    }
}