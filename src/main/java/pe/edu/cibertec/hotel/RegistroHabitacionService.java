package pe.edu.cibertec.hotel;

import java.time.LocalDate;

public class RegistroHabitacionService {

    private final FechaActual fechaActual;

    public RegistroHabitacionService(FechaActual fechaActual) {
        this.fechaActual = fechaActual;
    }

    public String registrar(String habitacion, String cliente, LocalDate fechaReserva) {
        return "El registro ha sido exitoso";
    }
}