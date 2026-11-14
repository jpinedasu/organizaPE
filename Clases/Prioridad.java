import java.time.temporal.ChronoUnit;

//Prioridad de una tarea. La calcula el sistema segun los dias que hay entre dos fechas
public enum Prioridad {
    BAJA,
    MEDIA,
    ALTA;

    //3 dias o menos = ALTA, hasta 7 dias = MEDIA, mas de 7 dias = BAJA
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
