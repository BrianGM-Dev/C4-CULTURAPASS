package pe.gob.entidad.reservas.domain.service;

import pe.gob.entidad.reservas.domain.model.vo.FechaReserva;

import java.time.Clock;
import java.time.LocalDateTime;

public class PoliticaReservaService {

    private final Clock clock;

    public PoliticaReservaService(Clock clock) {
        this.clock = clock;
    }

    public void validarCreacion(FechaReserva fechaReserva) {
        LocalDateTime ahora = LocalDateTime.now(clock);
        if (fechaReserva.value().isBefore(ahora)) {
            throw new BusinessException("La fecha de reserva no puede estar en el pasado.");
        }
        if (fechaReserva.value().isAfter(ahora.plusDays(365))) {
            throw new BusinessException("La fecha de reserva no puede superar 365 días en el futuro.");
        }
    }
}
