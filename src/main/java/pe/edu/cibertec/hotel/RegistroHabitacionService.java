package pe.edu.cibertec.hotel;

import java.time.LocalDate;

public class RegistroHabitacionService {

    private final FechaActual fechaActual;

    public RegistroHabitacionService(FechaActual fechaActual) {
        this.fechaActual = fechaActual;
    }

    public String registrar(String habitacion, String cliente, LocalDate fechaReserva) {
        if (habitacion == null || habitacion.isBlank()
                || cliente == null || cliente.isBlank()
                || fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        if (!habitacion.matches("[123][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }
        long letras = cliente.chars().filter(Character::isLetter).count();
        if (letras < 4) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!fechaReserva.isAfter(fechaActual.hoy())) {
            return "Debe ingresar una fecha valida";
        }
        return "El registro ha sido exitoso";
    }
}