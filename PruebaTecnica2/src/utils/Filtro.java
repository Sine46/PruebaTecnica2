package utils;
import entities.Vuelo;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Filtro {
    public static List<Vuelo> filtrarVuelos(List<Vuelo> vuelos, LocalDate fechaInicio, LocalDate fechaFin) {
        Optional<LocalDate> inicio = Optional.ofNullable(fechaInicio);
        Optional<LocalDate> fin = Optional.ofNullable(fechaFin);

        return vuelos.stream()
                .filter(vuelo -> inicio //filtra si la fecha inicio tiene valor
                        .map(i -> !vuelo.getFechaSalida().isBefore(i)) //evalua que la fecha de salida no sea antes que la fecha de inicio
                        .orElse(true) //si no hay una fecha de salida devuelve true, y no filtra nada
                ).filter(vuelo -> fin //misma idea que antes, pero con la fecha final
                        .map(f -> !vuelo.getFechaSalida().isAfter(f))
                        .orElse(true)
                ).sorted(Comparator.comparing(Vuelo::getFechaSalida)) //ordena los vuelos por fecha de salida
                .toList(); //convierte el stream en una lista de nuevo
    }
}
