package pe.gob.entidad.reservas.application.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.gob.entidad.reservas.application.dto.CrearReservaCommand;
import pe.gob.entidad.reservas.application.dto.ReservaDTO;
import pe.gob.entidad.reservas.application.port.in.CrearReserva;
import pe.gob.entidad.reservas.application.port.out.EventoPublisher;
import pe.gob.entidad.reservas.application.port.out.ReservaRepository;
import pe.gob.entidad.reservas.domain.event.ReservaCreadaEvent;
import pe.gob.entidad.reservas.domain.model.Reserva;
import pe.gob.entidad.reservas.domain.model.vo.FechaReserva;
import pe.gob.entidad.reservas.domain.model.vo.ReservaId;
import pe.gob.entidad.reservas.domain.service.PoliticaReservaService;

import java.time.Clock;
import java.time.Instant;

@Service
public class CrearReservaUseCase implements CrearReserva {

    private final ReservaRepository reservaRepository;
    private final EventoPublisher eventoPublisher;
    private final PoliticaReservaService politicaReservaService;
    private final Clock clock;

    public CrearReservaUseCase(ReservaRepository reservaRepository,
                              EventoPublisher eventoPublisher,
                              Clock clock) {
        this.reservaRepository = reservaRepository;
        this.eventoPublisher = eventoPublisher;
        this.clock = clock;
        this.politicaReservaService = new PoliticaReservaService(clock);
    }

    @Override
    @Transactional
    public ReservaDTO ejecutar(CrearReservaCommand command) {
        FechaReserva fecha = FechaReserva.of(command.fechaReserva());
        politicaReservaService.validarCreacion(fecha);

        Reserva reserva = Reserva.crear(ReservaId.newId(), fecha);
        Reserva saved = reservaRepository.save(reserva);

        eventoPublisher.publicar(new ReservaCreadaEvent(
                saved.id().value(),
                saved.fechaReserva().value(),
                Instant.now(clock)
        ));

        return new ReservaDTO(saved.id().toString(), saved.fechaReserva().value(), saved.estado().name());
    }
}
