import java.io.Serializable;
import java.util.ArrayList;

public class Usuario implements Serializable {
    private int id;
    private String nombre;
    private String contrasena;

    //Lista de todos los usuarios registrados (para evitar duplicados)
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private static int contador = 1;

    //Constructor: el id se asigna automaticamente
    public Usuario(String nombre, String contrasena) {
        this.id = contador;
        contador++;
        this.nombre = nombre;
        this.contrasena = contrasena;
    }

    //Devuelve la lista de usuarios registrados (la usa la ventana de registro)
    public static ArrayList<Usuario> getListaUsuarios() {
        return usuarios;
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

    //Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    //Metodo booleano: la contrasena debe tener minimo 6 caracteres, con al menos 1 letra y 1 numero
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

    //Metodo booleano: revisa si ya existe un usuario con ese nombre
    public static boolean existeNombre(String nombre) {
        for (Usuario u : usuarios) {
            if (u.getNombre().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    //Registra al usuario solo si la contrasena es valida y el nombre no esta repetido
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

    public String toString() {
        return "Usuario [id=" + id + ", nombre=" + nombre + "]";
    }
}
