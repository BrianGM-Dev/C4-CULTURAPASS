package pe.gob.entidad.reservas.web;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class CrearReservaRequest {

    @NotNull(message = "fechaReserva es obligatoria")
    private LocalDateTime fechaReserva;

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDateTime fechaReserva) {
        this.fechaReserva = fechaReserva;
    }
}
