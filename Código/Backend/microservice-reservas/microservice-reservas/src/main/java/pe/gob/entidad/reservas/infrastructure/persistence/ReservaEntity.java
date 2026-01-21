package pe.gob.entidad.reservas.infrastructure.persistence;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "reservas")
public class ReservaEntity {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "fecha_reserva", nullable = false)
    private LocalDateTime fechaReserva;

    @Column(name = "estado", nullable = false, length = 30)
    private String estado;

    protected ReservaEntity() { }

    public ReservaEntity(UUID id, LocalDateTime fechaReserva, String estado) {
        this.id = id;
        this.fechaReserva = fechaReserva;
        this.estado = estado;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    public String getEstado() {
        return estado;
    }

    public void setFechaReserva(LocalDateTime fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
