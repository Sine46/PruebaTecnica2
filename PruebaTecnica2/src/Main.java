import entities.Vuelo;
import utils.Filtro;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //Definir dos constantes de fecha
        LocalDate fechaInicio;
        LocalDate fechaFin;

        //Crear lista con vuelos de prueba
        List<Vuelo> listaVuelos = List.of(
                new Vuelo(101, "H001-V", "Iberia", "Madrid", "New York",
                        LocalDate.of(2026, 5, 20), LocalDate.of(2026, 5, 21)),
                new Vuelo(205, "A450-X", "Turkish Airlines", "Barcelona", "Estambul",
                        LocalDate.of(2026, 6, 2), LocalDate.of(2026, 6, 2)),
                new Vuelo(309, "L990-Z", "Lufthansa", "Madrid", "Berlin",
                        LocalDate.of(2026, 7, 10), LocalDate.of(2026, 7, 10)),
                new Vuelo(412, "AF220-Q", "Air France", "Paris", "Barcelona",
                        LocalDate.of(2026, 8, 5), LocalDate.of(2026, 8, 5)),
                new Vuelo(523, "EK778-M", "Emirates", "Dubai", "Madrid",
                        LocalDate.of(2026, 9, 14), LocalDate.of(2026, 9, 14)),
                new Vuelo(634, "BA330-P", "British Airways", "London", "New York",
                        LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 2)),
                new Vuelo(745, "AR125-B", "Aerolineas Argentinas", "Buenos Aires", "Madrid",
                        LocalDate.of(2026, 11, 20), LocalDate.of(2026, 11, 21)),
                new Vuelo(856, "DL880-K", "Delta Airlines", "New York", "Barcelona",
                        LocalDate.of(2026, 12, 3), LocalDate.of(2026, 12, 4)),
                new Vuelo(967, "LH450-T", "Lufthansa", "Frankfurt", "Tokyo",
                        LocalDate.of(2026, 6, 18), LocalDate.of(2026, 6, 19)),
                new Vuelo(108, "QR900-S", "Qatar Airways", "Doha", "Madrid",
                        LocalDate.of(2026, 7, 25), LocalDate.of(2026, 7, 25))
        );

        //Imprimir los vuelos
        System.out.printf("%-4s | %-7s | %-21s | %-13s | %-10s | %-10s | %-10s\n", "ID", "Nombre", "Aerolínea", "Origen", "Destino", "Salida", "Llegada");
        System.out.println("-------------------------------------------------------------------------------------------");

        for (Vuelo v : listaVuelos){
            System.out.print(v);
        }
    }
}
