package entities;

import java.time.LocalDate;

public class Vuelo {
    private int id;
    private String nombreVuelo;
    private String empresa;
    private String lugarSalida;
    private String lugarLlegada;
    private LocalDate fechaSalida;
    private LocalDate fechaLlegada;

    //CONSTRUCTOR
    public Vuelo(int id, String nombreVuelo, String empresa, String lugarSalida, String lugarLlegada, LocalDate fechaSalida, LocalDate fechaLlegada) {
        this.id = id;
        this.nombreVuelo = nombreVuelo;
        this.empresa = empresa;
        this.lugarSalida = lugarSalida;
        this.lugarLlegada = lugarLlegada;
        this.fechaSalida = fechaSalida;
        this.fechaLlegada = fechaLlegada;
    }

    //GETTER (solo se usa el de la fechaSalida, por eso es el unico que creo)

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    //ToString

    @Override
    public String toString() {
        return "Vuelo {" +
                "\nid=" + id +
                ", \nNombre Vuelo='" + nombreVuelo + '\'' +
                ", \nEmpresa='" + empresa + '\'' +
                ", \nLugar de Salida='" + lugarSalida + '\'' +
                ", \nLugar de Llegada='" + lugarLlegada + '\'' +
                ", \nFecha de Salida=" + fechaSalida +
                ", \nFecha de Llegada=" + fechaLlegada +
                "}\n"+
                "-------------------------------\n";
    }
}
