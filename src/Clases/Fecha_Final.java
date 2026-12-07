package Clases;

public class Fecha_Final extends Fecha {
	//Constructor por defecto: fecha de ahora
	public Fecha_Final() {
		super();
	}

	//Constructor con fecha elegida (ano, mes, dia, hora, minuto, segundo)
	public Fecha_Final(int ano, int mes, int dia, int hora, int min, int seg) {
		super(ano, mes, dia, hora, min, seg);
	}
}
