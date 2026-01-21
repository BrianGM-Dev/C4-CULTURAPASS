package pe.gob.entidad.reservas.application.usecase;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
