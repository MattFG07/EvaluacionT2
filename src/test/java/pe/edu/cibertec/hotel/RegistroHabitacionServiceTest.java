package pe.edu.cibertec.hotel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class RegistroHabitacionServiceTest {

    private RegistroHabitacionService service;

    @BeforeEach
    void setUp() {
        FechaActual fechaActual = mock(FechaActual.class);
        when(fechaActual.hoy()).thenReturn(LocalDate.of(2026, 12, 4));
        service = new RegistroHabitacionService(fechaActual);
    }

    @Test
    void test1_datosValidos_registroExitoso() {
        String resultado = service.registrar("101", "Carlos", LocalDate.of(2026, 12, 10));
        assertEquals("El registro ha sido exitoso", resultado);
    }

    @Test
    void test2_habitacionInvalida_muestraMensajeError() {
        String resultado = service.registrar("501", "Carlos", LocalDate.of(2026, 12, 10));
        assertEquals("Ingrese una habitación valida", resultado);
    }

    @Test
    void test3_nombreCorto_muestraMensajeError() {
        String resultado = service.registrar("101", "Ana", LocalDate.of(2026, 12, 10));
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
    }

    @Test
    void test4_fechaNoMayorAHoy_muestraMensajeError() {
        String resultado = service.registrar("101", "Carlos", LocalDate.of(2026, 12, 4));
        assertEquals("Debe ingresar una fecha valida", resultado);
    }

    @Test
    void test5_campoEnBlanco_muestraMensajeDatosRequeridos() {
        String resultado = service.registrar("", "Carlos", LocalDate.of(2026, 12, 10));
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }
}
