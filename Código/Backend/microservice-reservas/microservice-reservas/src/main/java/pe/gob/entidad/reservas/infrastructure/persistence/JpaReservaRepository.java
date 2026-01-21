package pe.gob.entidad.reservas.infrastructure.persistence;

import org.springframework.stereotype.Repository;
import pe.gob.entidad.reservas.application.port.out.ReservaRepository;
import pe.gob.entidad.reservas.domain.model.Reserva;
import pe.gob.entidad.reservas.domain.model.vo.ReservaId;

import java.util.Optional;

@Repository
public class JpaReservaRepository implements ReservaRepository {

    private final SpringDataReservaJpaRepository jpa;

    public JpaReservaRepository(SpringDataReservaJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Reserva save(Reserva reserva) {
        ReservaEntity saved = jpa.save(ReservaMapper.toEntity(reserva));
        return ReservaMapper.toDomain(saved);
    }

    @Override
    public Optional<Reserva> findById(ReservaId id) {
        return jpa.findById(id.value()).map(ReservaMapper::toDomain);
    }
}
