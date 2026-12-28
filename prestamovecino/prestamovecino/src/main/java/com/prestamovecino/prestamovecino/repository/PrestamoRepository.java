package com.prestamovecino.prestamovecino.repository;

import com.prestamovecino.prestamovecino.model.EstadoPrestamo;
import com.prestamovecino.prestamovecino.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
    List<Prestamo> findByEstadoOrderByFechaPrestamoDesc(EstadoPrestamo estado);
    List<Prestamo> findAllByOrderByFechaPrestamoDesc();
}
