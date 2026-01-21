package pe.gob.entidad.reservas.domain.model.vo;

import java.util.Objects;
import java.util.UUID;

public final class ReservaId {
    private final UUID value;

    private ReservaId(UUID value) {
        this.value = Objects.requireNonNull(value, "ReservaId no puede ser null");
    }

    public static ReservaId newId() {
        return new ReservaId(UUID.randomUUID());
    }

    public static ReservaId of(String value) {
        return new ReservaId(UUID.fromString(value));
    }

    public static ReservaId of(UUID value) {
        return new ReservaId(value);
    }

    public UUID value() {
        return value;
    }

    @Override
    public String toString() {
        return value.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ReservaId other)) return false;
        return value.equals(other.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}
