package proyecto;

import java.time.LocalDateTime;

public abstract class Fecha {
	private int ano;
	private int mes;
	private int dia;
	private int hora;
	private int minuto;
	private int segundo;
	
	LocalDateTime ahora = LocalDateTime.now();
	
	public Fecha() {
		ano = ahora.getYear();
		mes = ahora.getMonthValue();
		dia = ahora.getDayOfMonth();
		hora= ahora.getHour();
		minuto = ahora.getMinute();
		segundo= ahora.getSecond();
	}
	
	
	public Fecha(int Ano, int Mes, int Dia,int Hora, int min, int seg) {
		this.ano=Ano;
		this.mes=Mes;
		this.dia=Dia;
		this.hora=Hora;
		this.minuto=min;
		this.segundo=seg;
	}
	public int getAno() {
		return ano;
	}

	public int getMes() {
		return mes;
	}

	public int getDia() {
		return dia;
	}

	public int getHora() {
		return hora;
	}

	public int getMinuto() {
		return minuto;
	}
	public int getSegundo() {
		return segundo;
	}
	
	//Convierte a un formato que si pueda sumar fechas
	public LocalDateTime aLocalDateTime() {
		return LocalDateTime.of(ano, mes, dia, hora, minuto, segundo);
	}
	
	
	
}
