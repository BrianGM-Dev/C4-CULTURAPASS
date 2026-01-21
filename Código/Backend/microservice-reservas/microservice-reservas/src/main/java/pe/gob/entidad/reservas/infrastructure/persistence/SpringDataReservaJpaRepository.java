package pe.gob.entidad.reservas.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataReservaJpaRepository extends JpaRepository<ReservaEntity, UUID> {
}
