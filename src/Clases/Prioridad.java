package Clases;

import java.time.temporal.ChronoUnit;

public enum Prioridad {
    BAJA,
    MEDIA,
    ALTA;

    public static Prioridad establecerPrioridad(Fecha fechaInicio, Fecha fechaFinal) {
        long dias = ChronoUnit.DAYS.between(fechaInicio.aLocalDateTime(), fechaFinal.aLocalDateTime());
        if (dias <= 3) {
            return ALTA;
        }
        if (dias <= 7) {
            return MEDIA;
        }
        return BAJA;
    }
}