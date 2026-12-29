package com.prestamovecino.prestamovecino.controller;

import com.prestamovecino.prestamovecino.model.EstadoPrestamo;
import com.prestamovecino.prestamovecino.service.PrestamoService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Controller
@Validated
public class PrestamoWebController {

    private final PrestamoService service;

    public PrestamoWebController(PrestamoService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index(@RequestParam(required = false) EstadoPrestamo estado, Model model) {
        model.addAttribute("prestamos", service.listar(estado));
        model.addAttribute("estadoActual", estado);
        return "index";
    }

    @GetMapping("/prestamos/lista")
    public String listaFragmento(@RequestParam(required = false) EstadoPrestamo estado, Model model) {
        model.addAttribute("prestamos", service.listar(estado));
        model.addAttribute("estadoActual", estado);
        return "fragments/lista-prestamos :: lista";
    }

    @PostMapping("/prestamos")
    public String crear(
            @RequestParam @NotBlank String objeto,
            @RequestParam @NotBlank String prestatario,
            Model model
    ) {
        service.registrar(objeto, prestatario);
        model.addAttribute("prestamos", service.listar(null));
        model.addAttribute("estadoActual", null);
        return "fragments/lista-prestamos :: lista";
    }

    @PostMapping("/prestamos/{id}/devolver")
    public String devolver(
            @PathVariable Long id,
            @RequestParam(required = false) EstadoPrestamo estado,
            Model model
    ) {
        service.marcarDevuelto(id);
        model.addAttribute("prestamos", service.listar(estado));
        model.addAttribute("estadoActual", estado);
        return "fragments/lista-prestamos :: lista";
    }
}
