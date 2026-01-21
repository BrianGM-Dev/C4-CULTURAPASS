package pe.gob.entidad.reservas.application.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.gob.entidad.reservas.application.dto.ReservaDTO;
import pe.gob.entidad.reservas.application.port.in.CancelarReserva;
import pe.gob.entidad.reservas.application.port.out.ReservaRepository;
import pe.gob.entidad.reservas.domain.model.Reserva;
import pe.gob.entidad.reservas.domain.model.vo.ReservaId;

@Service
public class CancelarReservaUseCase implements CancelarReserva {

    private final ReservaRepository reservaRepository;

    public CancelarReservaUseCase(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    @Override
    @Transactional
    public ReservaDTO ejecutar(String reservaId) {
        ReservaId id = ReservaId.of(reservaId);
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Reserva no encontrada: " + reservaId));

        reserva.cancelar();
        Reserva saved = reservaRepository.save(reserva);

        return new ReservaDTO(saved.id().toString(), saved.fechaReserva().value(), saved.estado().name());
    }
}
