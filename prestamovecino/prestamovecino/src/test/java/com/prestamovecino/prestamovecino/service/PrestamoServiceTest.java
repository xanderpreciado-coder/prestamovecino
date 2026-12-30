package com.prestamovecino.prestamovecino.service;

import com.prestamovecino.prestamovecino.model.EstadoPrestamo;
import com.prestamovecino.prestamovecino.model.Prestamo;
import com.prestamovecino.prestamovecino.repository.PrestamoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PrestamoServiceTest {

    @Mock
    private PrestamoRepository repository;

    @InjectMocks
    private PrestamoService service;

    @Test
    void registrarDeberiaCrearPrestamoEnEstadoPrestado() {
        when(repository.save(any(Prestamo.class))).thenAnswer(inv -> inv.getArgument(0));

        Prestamo resultado = service.registrar("  Taladro  ", "  Ana  ");

        assertEquals("Taladro", resultado.getObjeto());
        assertEquals("Ana", resultado.getPrestatario());
        assertEquals(EstadoPrestamo.PRESTADO, resultado.getEstado());
        assertNull(resultado.getFechaDevolucion());
        verify(repository, times(1)).save(any(Prestamo.class));
    }

    @Test
    void marcarDevueltoDeberiaCambiarEstadoYSerIdempotente() {
        Prestamo prestamo = new Prestamo("Libro", "Luis");
        when(repository.findById(1L)).thenReturn(Optional.of(prestamo));
        when(repository.save(any(Prestamo.class))).thenAnswer(inv -> inv.getArgument(0));

        Prestamo primera = service.marcarDevuelto(1L);
        assertEquals(EstadoPrestamo.DEVUELTO, primera.getEstado());
        assertNotNull(primera.getFechaDevolucion());

        Prestamo segunda = service.marcarDevuelto(1L);
        assertEquals(EstadoPrestamo.DEVUELTO, segunda.getEstado());
        verify(repository, times(1)).save(any(Prestamo.class));
    }
}