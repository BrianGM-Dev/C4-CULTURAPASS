package pe.gob.entidad.reservas.domain.event;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

public record ReservaCreadaEvent(
        UUID reservaId,
        LocalDateTime fechaReserva,
        Instant occurredAt
) {}
