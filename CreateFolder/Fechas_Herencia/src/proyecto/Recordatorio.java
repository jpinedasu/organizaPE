package proyecto;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Recordatorio extends Fecha{
	private Fecha_Final fechaFinal;
	private Prioridad Pri;
	LocalDateTime fin = this.fechaFinal.aLocalDateTime();
	
	public Recordatorio(Fecha_Final fech, Prioridad pri) {
		super();
		this.fechaFinal=fech;
		this.Pri=pri;
	}
	
	public boolean faltan12Horas() {
		LocalDateTime ahoraHoras = LocalDateTime.now();
		long quedanHoras = ChronoUnit.HOURS.between(ahoraHoras, fin);
		
		//como este metodo redondea hacia abajo, mejor sera un margen de 1hora
		if (quedanHoras ==11) {
			return true;
		}
		
		return false;
	}
	
	public boolean falta321Dia() {
		LocalDateTime ahoraDias = LocalDateTime.now();
		long quedanHoras = ChronoUnit.DAYS.between(ahoraDias, fin);
		
		//como este metodo redondea hacia abajo, mejor sera un margen de 1dia
		if (quedanHoras ==0) {
			return true;
		}
		if (quedanHoras ==1) {
			return true;
		}if (quedanHoras ==2) {
			return true;
		}
		return false;
	}
}
