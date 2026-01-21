package pe.gob.entidad.reservas.domain.model.vo;

import java.time.LocalDateTime;
import java.util.Objects;

public final class FechaReserva {
    private final LocalDateTime value;

    private FechaReserva(LocalDateTime value) {
        this.value = Objects.requireNonNull(value, "FechaReserva no puede ser null");
    }

    public static FechaReserva of(LocalDateTime value) {
        return new FechaReserva(value);
    }

    public LocalDateTime value() {
        return value;
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
