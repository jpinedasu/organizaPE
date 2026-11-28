import java.io.*;

public class Curso implements Serializable {
    private String materia;
    private int creditos;
    private String dia;
    //Constructor
    public Curso(String materia, int creditos) {
        this.materia = materia;
        this.creditos = creditos;
    }
    //Getters
    public String getMateria() {
        return materia;
    }
    public int getCreditos() {
        return creditos;
    }
    public String getDia() {
        return dia;
    }
    //Setters
    public void setMateria(String materia) {
        this.materia = materia;
    }
    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }
}
