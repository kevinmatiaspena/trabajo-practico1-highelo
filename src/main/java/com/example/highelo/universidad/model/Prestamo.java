package com.example.highelo.universidad.model;

import java.time.LocalDate;
import java.util.Objects;


public class Prestamo {

    private Libro libro;
    private Estudiante estudiante;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Prestamo() {
    }

    public Prestamo(Libro libro, Estudiante estudiante, LocalDate fechaPrestamo, LocalDate fechaDevolucion) {
        this.libro = libro;
        this.estudiante = estudiante;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    private String obtenerIsbnLibro() {
        if (libro == null) {
            return null;
        }
        return libro.getIsbn();
    }

    private String obtenerLegajoEstudiante() {
        if (estudiante == null) {
            return null;
        }
        return estudiante.getLegajo();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Prestamo)) {
            return false;
        }

        Prestamo otroPrestamo = (Prestamo) obj;

        return Objects.equals(this.obtenerIsbnLibro(), otroPrestamo.obtenerIsbnLibro()) &&
               Objects.equals(this.obtenerLegajoEstudiante(), otroPrestamo.obtenerLegajoEstudiante());
    }

    @Override
    public int hashCode() {
        return Objects.hash(obtenerIsbnLibro(), obtenerLegajoEstudiante());
    }

    @Override
    public String toString() {
        return "Prestamo{" +
                "libro=" + libro +
                ", estudiante=" + estudiante +
                ", fechaPrestamo=" + fechaPrestamo +
                ", fechaDevolucion=" + fechaDevolucion +
                '}';
    }
}