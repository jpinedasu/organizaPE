import java.io.Serializable;
import java.util.ArrayList;
public class Usuario implements Serializable {
    private int id;
    private String nombre;
    private String contrasena;

    //Lista de todos los usuarios registrados (para evitar duplicados)
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private static int contador = 1;
    //Usuario que inicio sesion 
    private static Usuario actual = null;

    //Id asignado automaticamente
    public Usuario(String nombre, String contrasena) {
        this.id = contador;
        contador++;
        this.nombre = nombre;
        this.contrasena = contrasena;
    }

    //Devuelve la lista de usuarios registrados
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

    //Se revisa si ya existe un usuario con el mismo nombre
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

    //Comprueba nombre y contrasena; si son correctos queda como usuario actual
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

    public String toString() {
        return "Usuario [id=" + id + ", nombre=" + nombre + "]";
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
    new java.io.File("src").mkdirs(); //crea la carpeta si no existe
    try (java.io.ObjectOutputStream salida =
            new java.io.ObjectOutputStream(
                new java.io.FileOutputStream("src/info_Usuarios.dat"))) {

        salida.writeObject(usuarios);

    } catch (java.io.IOException e) {
        System.out.println("Error al guardar usuarios: " + e.getMessage());
    }
  }

    @SuppressWarnings("unchecked")
    public static void cargarUsuarios() {
    java.io.File archivo = new java.io.File("src/info_Usuarios.dat");

    if (!archivo.exists()) {
        return;
    }

    try (java.io.ObjectInputStream entrada =
            new java.io.ObjectInputStream(
                new java.io.FileInputStream(archivo))) {

        usuarios = (ArrayList<Usuario>) entrada.readObject();

        int mayorId = 0;

        for (Usuario u : usuarios) {
            if (u.getId() > mayorId) {
                mayorId = u.getId();
            }
        }

        contador = mayorId + 1;

    } catch (java.io.IOException | ClassNotFoundException e) {
        System.out.println("Error al cargar usuarios: " + e.getMessage());
    }
  }
}
