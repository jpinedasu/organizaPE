package Clases;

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

    // Minutos que faltan para la fecha final (negativo si ya paso)
    private long minutosRestantes() {
        return ChronoUnit.MINUTES.between(LocalDateTime.now(), fechaFinal.aLocalDateTime());
    }

    // Comprueba si faltan 12 horas o menos (y todavia no vence)
    public boolean faltan12Horas() {
        long min = minutosRestantes();
        return min >= 0 && min <= 12 * 60;
    }

    // Comprueba si faltan mas de 12 horas pero menos de 3 dias
    public boolean falta321Dia() {
        long min = minutosRestantes();
        return min > 12 * 60 && min < 3 * 24 * 60;
    }
}
