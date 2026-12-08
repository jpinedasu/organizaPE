package Clases;

public class Fecha_Inicio extends Fecha{
	//Constructor por defecto: fecha de ahora
	public Fecha_Inicio() {
		super();
	}

	//Constructor con fecha elegida (ano, mes, dia, hora, minuto, segundo)
	public Fecha_Inicio(int ano, int mes, int dia, int hora, int min, int seg) {
		super(ano, mes, dia, hora, min, seg);
	}
}
