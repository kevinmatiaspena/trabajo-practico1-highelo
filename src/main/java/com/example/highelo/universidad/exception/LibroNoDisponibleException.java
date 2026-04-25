package com.example.highelo.universidad.exception;

/**
 * Se lanza cuando se intenta prestar un libro que no está disponible.
 */
public class LibroNoDisponibleException extends Exception {

    public LibroNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}