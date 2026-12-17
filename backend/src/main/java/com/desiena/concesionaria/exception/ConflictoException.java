package com.desiena.concesionaria.exception;

/** Se lanza cuando la operación choca con los datos existentes (duplicados, datos en uso). Se responde con 409. */
public class ConflictoException extends RuntimeException {

    public ConflictoException(String mensaje) {
        super(mensaje);
    }
}
