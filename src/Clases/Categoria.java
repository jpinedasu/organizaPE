package Clases;

import java.io.*;

public class Categoria implements Serializable {
    private String tipo;
    private Curso materia;
    //Constructor
    public Categoria(String tipo, Curso materia) {
        this.tipo = tipo;
        this.materia = materia;
    }
    //Getters
    public String getTipo() {
        return tipo;
    }
    public Curso getMateria() {
        return materia;
    }
    //Setters
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public void setMateria(Curso materia) {
        this.materia = materia;
    }
}
