package com.example.highelo.universidad.service;

import com.example.highelo.universidad.exception.EstudianteNoEncontradoException;
import com.example.highelo.universidad.exception.LibroNoDisponibleException;
import com.example.highelo.universidad.exception.LimitePrestamosExcedidoException;
import com.example.highelo.universidad.model.Estudiante;
import com.example.highelo.universidad.model.Libro;
import com.example.highelo.universidad.model.Prestamo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;


public class BibliotecaService {

    private static final int LIMITE_PRESTAMOS = 3;
    private static final int DIAS_PRESTAMO = 15;

    private ArrayList<Libro> catalogoLibros;
    private HashMap<String, Estudiante> registroEstudiantes;
    private HashSet<Prestamo> prestamosActivos;

    public BibliotecaService() {
        this.catalogoLibros = new ArrayList<>();
        this.registroEstudiantes = new HashMap<>();
        this.prestamosActivos = new HashSet<>();
    }

    public void agregarLibro(Libro libro) {
        catalogoLibros.add(libro);
    }

    public void agregarEstudiante(Estudiante estudiante) {
        registroEstudiantes.put(estudiante.getLegajo(), estudiante);
    }

    public Prestamo registrarPrestamo(String isbn, String legajo)
            throws EstudianteNoEncontradoException,
                   LibroNoDisponibleException,
                   LimitePrestamosExcedidoException {

        Estudiante estudiante = registroEstudiantes.get(legajo);

        if (estudiante == null) {
            throw new EstudianteNoEncontradoException(
                    "No existe un estudiante registrado con el legajo: " + legajo
            );
        }

        Libro libro = buscarLibroPorIsbn(isbn);

        if (libro == null) {
            throw new LibroNoDisponibleException(
                    "No existe un libro registrado con el ISBN: " + isbn
            );
        }

        if (!libro.isDisponible()) {
            throw new LibroNoDisponibleException(
                    "El libro '" + libro.getTitulo() + "' no está disponible para préstamo."
            );
        }

        int cantidadPrestamos = contarPrestamosActivosPorEstudiante(legajo);

        if (cantidadPrestamos >= LIMITE_PRESTAMOS) {
            throw new LimitePrestamosExcedidoException(
                    "El estudiante " + estudiante.getNombre() + " ya posee 3 préstamos activos."
            );
        }

        Prestamo prestamo = new Prestamo(
                libro,
                estudiante,
                LocalDate.now(),
                null
        );

        libro.setDisponible(false);
        prestamosActivos.add(prestamo);

        return prestamo;
    }

    public double registrarDevolucion(String isbn, String legajo, LocalDate fechaRealDevolucion, double valorLibro) {
        Prestamo prestamo = buscarPrestamoActivo(isbn, legajo);

        if (prestamo == null) {
            throw new IllegalArgumentException(
                    "No existe un préstamo activo para el ISBN " + isbn + " y legajo " + legajo
            );
        }

        LocalDate fechaLimiteDevolucion = prestamo.getFechaPrestamo().plusDays(DIAS_PRESTAMO);

        long diasRetrasoLong = ChronoUnit.DAYS.between(fechaLimiteDevolucion, fechaRealDevolucion);

        int diasRetraso = 0;

        if (diasRetrasoLong > 0) {
            diasRetraso = (int) diasRetrasoLong;
        }

        double multa = calcularMulta(diasRetraso, valorLibro);

        prestamo.setFechaDevolucion(fechaRealDevolucion);
        prestamo.getLibro().setDisponible(true);

        prestamosActivos.remove(prestamo);

        return multa;
    }

    public ArrayList<Libro> buscarLibrosPorTitulo(String textoBusqueda) {
        ArrayList<Libro> resultado = new ArrayList<>();

        for (Libro libro : catalogoLibros) {
            if (libro.getTitulo().toLowerCase().contains(textoBusqueda.toLowerCase())) {
                resultado.add(libro);
            }
        }

        return resultado;
    }

    public ArrayList<Prestamo> listarPrestamosPorEstudiante(String legajo)
            throws EstudianteNoEncontradoException {

        if (!registroEstudiantes.containsKey(legajo)) {
            throw new EstudianteNoEncontradoException(
                    "No existe un estudiante registrado con el legajo: " + legajo
            );
        }

        ArrayList<Prestamo> resultado = new ArrayList<>();

        for (Prestamo prestamo : prestamosActivos) {
            if (prestamo.getEstudiante().getLegajo().equals(legajo)) {
                resultado.add(prestamo);
            }
        }

        return resultado;
    }

    public double calcularMulta(int diasRetraso, double valorLibro) {
        if (diasRetraso <= 0) {
            return 0;
        }

        if (diasRetraso > 30) {
            return calcularMulta(30, valorLibro);
        }

        double multaPorDia = valorLibro * 0.01;

        return multaPorDia + calcularMulta(diasRetraso - 1, valorLibro);
    }

    private Libro buscarLibroPorIsbn(String isbn) {
        for (Libro libro : catalogoLibros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }

        return null;
    }

    private Prestamo buscarPrestamoActivo(String isbn, String legajo) {
        for (Prestamo prestamo : prestamosActivos) {
            boolean mismoLibro = prestamo.getLibro().getIsbn().equals(isbn);
            boolean mismoEstudiante = prestamo.getEstudiante().getLegajo().equals(legajo);

            if (mismoLibro && mismoEstudiante) {
                return prestamo;
            }
        }

        return null;
    }

    private int contarPrestamosActivosPorEstudiante(String legajo) {
        int contador = 0;

        for (Prestamo prestamo : prestamosActivos) {
            if (prestamo.getEstudiante().getLegajo().equals(legajo)) {
                contador++;
            }
        }

        return contador;
    }
}