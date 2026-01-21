package pe.gob.entidad.reservas.application.port.out;

import pe.gob.entidad.reservas.domain.model.Reserva;
import pe.gob.entidad.reservas.domain.model.vo.ReservaId;

import java.util.Optional;

public interface ReservaRepository {
    Reserva save(Reserva reserva);
    Optional<Reserva> findById(ReservaId id);
}
