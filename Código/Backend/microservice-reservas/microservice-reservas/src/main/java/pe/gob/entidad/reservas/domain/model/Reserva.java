package pe.gob.entidad.reservas.domain.model;

import pe.gob.entidad.reservas.domain.model.vo.FechaReserva;
import pe.gob.entidad.reservas.domain.model.vo.ReservaId;
import pe.gob.entidad.reservas.domain.service.BusinessException;

import java.util.Objects;

public class Reserva {

    private final ReservaId id;
    private FechaReserva fechaReserva;
    private EstadoReserva estado;

    private Reserva(ReservaId id, FechaReserva fechaReserva, EstadoReserva estado) {
        this.id = Objects.requireNonNull(id, "id");
        this.fechaReserva = Objects.requireNonNull(fechaReserva, "fechaReserva");
        this.estado = Objects.requireNonNull(estado, "estado");
    }

    public static Reserva crear(ReservaId id, FechaReserva fechaReserva) {
        return new Reserva(id, fechaReserva, EstadoReserva.CREADA);
    }

    public void cancelar() {
        if (this.estado == EstadoReserva.CANCELADA) {
            throw new BusinessException("La reserva ya se encuentra cancelada.");
        }
        this.estado = EstadoReserva.CANCELADA;
    }

    public ReservaId id() {
        return id;
    }

    public FechaReserva fechaReserva() {
        return fechaReserva;
    }

    public EstadoReserva estado() {
        return estado;
    }
}
