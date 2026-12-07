package Clases;

import java.time.LocalDateTime;

//Estado de una tarea uso de enum
public enum Estado {
    NO_COMPLETADO, //Estado por defecto al crear una tarea
    COMPLETADO,
    PASADO;

    //Decide el estado segun la fecha limite
    //Si ya estaba COMPLETADO se mantiene, si ya paso la fecha final pasa a PASADO
    public static Estado establecerEstado(Estado actual, Fecha fechaFinal) {
        if (actual == COMPLETADO) {
            return COMPLETADO;
        }
        LocalDateTime ahora = LocalDateTime.now();
        if (ahora.isAfter(fechaFinal.aLocalDateTime())) {
            return PASADO;
        }
        return NO_COMPLETADO;
    }
}