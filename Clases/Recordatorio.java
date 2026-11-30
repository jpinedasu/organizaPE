import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
public class Recordatorio extends Fecha {
    private Fecha_Final fechaFinal;
    private Prioridad pri;

    public Recordatorio(Fecha_Final fech, Prioridad pri) {
        super();
        this.fechaFinal = fech;
        this.pri = pri;
    }

    // Comprueba si faltan aproximadamente 12 horas
    public boolean faltan12Horas() {
        LocalDateTime ahoraHoras = LocalDateTime.now();
        LocalDateTime fin = fechaFinal.aLocalDateTime();
        long quedanHoras = ChronoUnit.HOURS.between(
            ahoraHoras, fin
        );
        return quedanHoras == 11;
    }
    // Comprueba si faltan 3, 2 o 1 dias
    public boolean falta321Dia() {
        LocalDateTime ahoraDias = LocalDateTime.now();
        LocalDateTime fin = fechaFinal.aLocalDateTime();
        long quedanDias = ChronoUnit.DAYS.between(
            ahoraDias, fin
        );
        return quedanDias >= 0 && quedanDias <= 2;
    }
}