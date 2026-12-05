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
     long min = ChronoUnit.MINUTES.between(LocalDateTime.now(), fechaFinal.aLocalDateTime());
    return min >= 0 && min <= 12 * 60;
    }
    //Comprueba si faltan aproximadamente 3 días
    public boolean falta321Dia() {
     long min = ChronoUnit.MINUTES.between(LocalDateTime.now(), fechaFinal.aLocalDateTime());
     return min > 12 * 60 && min < 3 * 24 * 60;
    }
}
