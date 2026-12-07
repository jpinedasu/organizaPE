package Clases;

import java.io.*;
import java.util.ArrayList;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String nombre;
    private String contrasena;
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private static int contador = 1;
    private static Usuario actual = null;
    
    private static final String ARCHIVO = "datos/usuarios.dat";
    public Usuario(String nombre, String contrasena) {
        this.id = contador++;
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

    public static boolean existeNombre(String nombre) {
        for (Usuario u : usuarios) {
            if (u.getNombre().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }
    public static boolean registrar(Usuario usuario) {

        if (!usuario.validarContra()) {
            return false;
        }
        if (existeNombre(usuario.getNombre())) {
            return false;
        }
        usuarios.add(usuario);
        return true;
    }

    public static boolean iniciarSesion(String nombre, String contrasena) {
        Usuario u = buscarUsuario(nombre);
        if (u != null && u.getContrasena().equals(contrasena)) {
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

    public static Usuario buscarUsuario(String nombre) {
        for (Usuario u : usuarios) {
            if (u.getNombre().equalsIgnoreCase(nombre)) {
                return u;
            }
        }
        return null;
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