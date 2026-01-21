package pe.gob.entidad.reservas.application.port.in;

import pe.gob.entidad.reservas.application.dto.CrearReservaCommand;
import pe.gob.entidad.reservas.application.dto.ReservaDTO;

public interface CrearReserva {
    ReservaDTO ejecutar(CrearReservaCommand command);
}
