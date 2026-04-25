package com.example.highelo.universidad.ui;

import com.example.highelo.universidad.exception.EstudianteNoEncontradoException;
import com.example.highelo.universidad.exception.LibroNoDisponibleException;
import com.example.highelo.universidad.exception.LimitePrestamosExcedidoException;
import com.example.highelo.universidad.model.Estudiante;
import com.example.highelo.universidad.model.Libro;
import com.example.highelo.universidad.model.Prestamo;
import com.example.highelo.universidad.service.BibliotecaService;

import java.time.LocalDate;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println(" Sistema de Gestion de Biblioteca");
        System.out.println("======================================");

        BibliotecaService biblioteca = new BibliotecaService();

        Libro libro1 = new Libro("ISBN-001", "Programacion Java", "Deitel", 2020, true);
        Libro libro2 = new Libro("ISBN-002", "El duelo", "Gabriel Rolon", 2020, true);
        Libro libro3 = new Libro("ISBN-003", "100 años de soledad", "Gabriel Garcia Marquez", 1967, true);
        Libro libro4 = new Libro("ISBN-004", "Algoritmos en Java", "Robert Sedgewick", 2019, true);
        Libro libro5 = new Libro("ISBN-005", "Base de Datos", "Silberschatz", 2021, true);

        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        biblioteca.agregarLibro(libro3);
        biblioteca.agregarLibro(libro4);
        biblioteca.agregarLibro(libro5);

        Estudiante estudiante1 = new Estudiante("E001", "Kevin Peña", "Ingenieria en Sistemas", "kevinmati98@email.com");
        Estudiante estudiante2 = new Estudiante("E002", "Elias Luna", "Ingenieria sistemas", "eliasluna20@email.com");
        Estudiante estudiante3 = new Estudiante("E003", "Jenifer Espeche", "Licenciatura en Sistemas", "jeniferespeche@email.com");

        biblioteca.agregarEstudiante(estudiante1);
        biblioteca.agregarEstudiante(estudiante2);
        biblioteca.agregarEstudiante(estudiante3);

        System.out.println("\n--- Prestamo exitoso ---");

        try {
            Prestamo prestamo1 = biblioteca.registrarPrestamo("ISBN-001", "E001");
            System.out.println("Prestamo registrado correctamente:");
            System.out.println(prestamo1);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n--- Excepcion: Libro no disponible ---");

        try {
            biblioteca.registrarPrestamo("ISBN-001", "E002");
        } catch (LibroNoDisponibleException e) {
            System.out.println("Se capturo LibroNoDisponibleException:");
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Otra excepcion: " + e.getMessage());
        }

        System.out.println("\n--- Excepcion: Estudiante no encontrado ---");

        try {
            biblioteca.registrarPrestamo("ISBN-002", "E999");
        } catch (EstudianteNoEncontradoException e) {
            System.out.println("Se capturo EstudianteNoEncontradoException:");
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Otra excepcion: " + e.getMessage());
        }

        System.out.println("\n--- Excepcion: Limite de prestamos excedido ---");

        try {
            biblioteca.registrarPrestamo("ISBN-002", "E001");
            biblioteca.registrarPrestamo("ISBN-003", "E001");

            biblioteca.registrarPrestamo("ISBN-004", "E001");
        } catch (LimitePrestamosExcedidoException e) {
            System.out.println("Se capturo LimitePrestamosExcedidoException:");
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Otra excepcion: " + e.getMessage());
        }

        System.out.println("\n--- Busqueda parcial de libros por titulo ---");

        ArrayList<Libro> librosEncontrados = biblioteca.buscarLibrosPorTitulo("java");

        for (Libro libro : librosEncontrados) {
            System.out.println(libro);
        }

        System.out.println("\n--- Listado de prestamos por estudiante ---");

        try {
            ArrayList<Prestamo> prestamosKevin = biblioteca.listarPrestamosPorEstudiante("E001");

            for (Prestamo prestamo : prestamosKevin) {
                System.out.println(prestamo);
            }
        } catch (EstudianteNoEncontradoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n--- Registro de devolucion con multa ---");

        try {
            LocalDate fechaSimuladaDevolucion = LocalDate.now().plusDays(30);
            double valorLibro = 10000;

            double multa = biblioteca.registrarDevolucion(
                    "ISBN-001",
                    "E001",
                    fechaSimuladaDevolucion,
                    valorLibro
            );

            System.out.println("Devolucion registrada correctamente.");
            System.out.println("Multa calculada: $" + multa);
        } catch (Exception e) {
            System.out.println("Error al registrar devolucion: " + e.getMessage());
        }

        System.out.println("\n--- Calculo recursivo de multa con 15 dias de retraso ---");

        double multa15Dias = biblioteca.calcularMulta(15, 10000);

        System.out.println("Valor del libro: $10000");
        System.out.println("Dias de retraso: 15");
        System.out.println("Multa calculada: $" + multa15Dias);
    }
}