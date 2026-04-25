package com.example.highelo.universidad.exception;

/**
 * Se lanza cuando no existe un estudiante para el legajo consultado.
 */
public class EstudianteNoEncontradoException extends Exception {

    public EstudianteNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
