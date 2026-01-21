package pe.gob.entidad.reservas.web;

import java.time.LocalDateTime;

public class ReservaResponse {
    private String id;
    private LocalDateTime fechaReserva;
    private String estado;

    public ReservaResponse() {}

    public ReservaResponse(String id, LocalDateTime fechaReserva, String estado) {
        this.id = id;
        this.fechaReserva = fechaReserva;
        this.estado = estado;
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    public String getEstado() {
        return estado;
    }
}
