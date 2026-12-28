package com.prestamovecino.prestamovecino.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Entity
@Table(name = "prestamo")
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del objeto es obligatorio")
    @Size(max = 120, message = "Máximo 120 caracteres")
    @Column(nullable = false, length = 120)
    private String objeto;

    @NotBlank(message = "El nombre de quien lo pide es obligatorio")
    @Size(max = 100, message = "Máximo 100 caracteres")
    @Column(nullable = false, length = 100)
    private String prestatario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoPrestamo estado = EstadoPrestamo.PRESTADO;

    @Column(name = "fecha_prestamo", nullable = false)
    private LocalDate fechaPrestamo = LocalDate.now();

    @Column(name = "fecha_devolucion")
    private LocalDate fechaDevolucion;

    public Prestamo() {}

    public Prestamo(String objeto, String prestatario) {
        this.objeto = objeto;
        this.prestatario = prestatario;
        this.estado = EstadoPrestamo.PRESTADO;
        this.fechaPrestamo = LocalDate.now();
    }

    // Getters y Setters
    public Long getId() { return id; }
    public String getObjeto() { return objeto; }
    public void setObjeto(String objeto) { this.objeto = objeto; }
    public String getPrestatario() { return prestatario; }
    public void setPrestatario(String prestatario) { this.prestatario = prestatario; }
    public EstadoPrestamo getEstado() { return estado; }
    public void setEstado(EstadoPrestamo estado) { this.estado = estado; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(LocalDate fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }
    public LocalDate getFechaDevolucion() { return fechaDevolucion; }
    public void setFechaDevolucion(LocalDate fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }
}