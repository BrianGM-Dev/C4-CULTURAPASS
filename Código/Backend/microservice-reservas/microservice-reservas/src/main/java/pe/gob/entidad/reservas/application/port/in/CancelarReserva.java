package pe.gob.entidad.reservas.application.port.in;

import pe.gob.entidad.reservas.application.dto.ReservaDTO;

public interface CancelarReserva {
    ReservaDTO ejecutar(String reservaId);
}
