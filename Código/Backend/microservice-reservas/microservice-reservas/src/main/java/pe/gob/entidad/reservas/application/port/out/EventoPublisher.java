package pe.gob.entidad.reservas.application.port.out;

import pe.gob.entidad.reservas.domain.event.ReservaCreadaEvent;

public interface EventoPublisher {
    void publicar(ReservaCreadaEvent event);
}
