package com.prestamovecino.prestamovecino.controller;

import com.prestamovecino.prestamovecino.model.EstadoPrestamo;
import com.prestamovecino.prestamovecino.model.Prestamo;
import com.prestamovecino.prestamovecino.service.PrestamoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoApiController {

    private final PrestamoService service;

    public PrestamoApiController(PrestamoService service) {
        this.service = service;
    }

    public record CrearPrestamoRequest(
            @NotBlank String objeto,
            @NotBlank String prestatario
    ) {}

    @GetMapping
    public List<Prestamo> listar(@RequestParam(required = false) EstadoPrestamo estado) {
        return service.listar(estado);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Prestamo crear(@Valid @RequestBody CrearPrestamoRequest request) {
        return service.registrar(request.objeto(), request.prestatario());
    }

    @PatchMapping("/{id}/devolver")
    public Prestamo devolver(@PathVariable Long id) {
        return service.marcarDevuelto(id);
    }
}