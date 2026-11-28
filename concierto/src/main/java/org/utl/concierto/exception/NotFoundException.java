package org.utl.concierto.exception;

/** Error utilizado cuando no se encuentra un concierto solicitado. */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
