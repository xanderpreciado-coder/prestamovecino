package com.prestamovecino.prestamovecino.service;

import com.prestamovecino.prestamovecino.model.EstadoPrestamo;
import com.prestamovecino.prestamovecino.model.Prestamo;
import com.prestamovecino.prestamovecino.repository.PrestamoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class PrestamoService {

    private final PrestamoRepository repository;

    public PrestamoService(PrestamoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Prestamo> listar(EstadoPrestamo estado) {
        if (estado == null) {
            return repository.findAllByOrderByFechaPrestamoDesc();
        }
        return repository.findByEstadoOrderByFechaPrestamoDesc(estado);
    }

    @Transactional
    public Prestamo registrar(String objeto, String prestatario) {
        Prestamo prestamo = new Prestamo(objeto.trim(), prestatario.trim());
        return repository.save(prestamo);
    }

    @Transactional
    public Prestamo marcarDevuelto(Long id) {
        Prestamo prestamo = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Préstamo no encontrado con id: " + id));

        if (prestamo.getEstado() == EstadoPrestamo.DEVUELTO) {
            return prestamo; // Idempotente: evita error si hacen doble clic
        }

        prestamo.setEstado(EstadoPrestamo.DEVUELTO);
        prestamo.setFechaDevolucion(LocalDate.now());
        return repository.save(prestamo);
    }
}
