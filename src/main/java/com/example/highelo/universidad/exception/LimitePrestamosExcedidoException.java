package com.example.highelo.universidad.exception;

/**
 * Se lanza cuando un estudiante supera el límite permitido de préstamos activos.
 */
public class LimitePrestamosExcedidoException extends Exception {

    public LimitePrestamosExcedidoException(String mensaje) {
        super(mensaje);
    }
}