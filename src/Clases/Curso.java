package Clases;

import java.io.*;

public class Curso implements Serializable {
    private String materia;
    private int creditos;
    private String dia;
    private int id;
    

    //Constructor
    public Curso(String materia, int creditos) {
        this.materia = materia;
        this.creditos = creditos;
    }

    public Curso(int id, String materia, String dia, int creditos) {
    this.id = id;
    this.materia = materia;
    this.dia = dia;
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

    public int getId() {
    return id;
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
    public void setId(int id) {
        this.id = id;
    }
}
