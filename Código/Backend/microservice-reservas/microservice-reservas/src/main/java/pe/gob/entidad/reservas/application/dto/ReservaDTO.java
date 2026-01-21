package pe.gob.entidad.reservas.application.dto;

import java.time.LocalDateTime;

public record ReservaDTO(
        String id,
        LocalDateTime fechaReserva,
        String estado
) {}
