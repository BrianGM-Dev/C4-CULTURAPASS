package pe.gob.entidad.reservas.infrastructure.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import pe.gob.entidad.reservas.application.port.out.EventoPublisher;
import pe.gob.entidad.reservas.domain.event.ReservaCreadaEvent;

@Profile("!kafka")
@Component
public class LogEventoPublisher implements EventoPublisher {

    private static final Logger log = LoggerFactory.getLogger(LogEventoPublisher.class);

    @Override
    public void publicar(ReservaCreadaEvent event) {
        log.info("EVENTO ReservaCreadaEvent => reservaId={}, fechaReserva={}, occurredAt={}",
                event.reservaId(), event.fechaReserva(), event.occurredAt());
    }
}
