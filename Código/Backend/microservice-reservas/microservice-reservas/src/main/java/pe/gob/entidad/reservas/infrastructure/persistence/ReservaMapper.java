package pe.gob.entidad.reservas.infrastructure.persistence;

import pe.gob.entidad.reservas.domain.model.EstadoReserva;
import pe.gob.entidad.reservas.domain.model.Reserva;
import pe.gob.entidad.reservas.domain.model.vo.FechaReserva;
import pe.gob.entidad.reservas.domain.model.vo.ReservaId;

public final class ReservaMapper {
    private ReservaMapper() {}

    public static ReservaEntity toEntity(Reserva reserva) {
        return new ReservaEntity(
                reserva.id().value(),
                reserva.fechaReserva().value(),
                reserva.estado().name()
        );
    }

    public static Reserva toDomain(ReservaEntity entity) {
        Reserva reserva = Reserva.crear(
                ReservaId.of(entity.getId()),
                FechaReserva.of(entity.getFechaReserva())
        );
        if (EstadoReserva.CANCELADA.name().equals(entity.getEstado())) {
            reserva.cancelar();
        }
        return reserva;
    }
}
