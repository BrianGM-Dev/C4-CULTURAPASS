package pe.gob.entidad.reservas.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pe.gob.entidad.reservas.application.dto.CrearReservaCommand;
import pe.gob.entidad.reservas.application.dto.ReservaDTO;
import pe.gob.entidad.reservas.application.port.in.CancelarReserva;
import pe.gob.entidad.reservas.application.port.in.CrearReserva;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final CrearReserva crearReserva;
    private final CancelarReserva cancelarReserva;

    public ReservaController(CrearReserva crearReserva, CancelarReserva cancelarReserva) {
        this.crearReserva = crearReserva;
        this.cancelarReserva = cancelarReserva;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservaResponse crear(@Valid @RequestBody CrearReservaRequest request) {
        ReservaDTO dto = crearReserva.ejecutar(new CrearReservaCommand(request.getFechaReserva()));
        return new ReservaResponse(dto.id(), dto.fechaReserva(), dto.estado());
    }

    @PostMapping("/{id}/cancelar")
    public ReservaResponse cancelar(@PathVariable("id") String id) {
        ReservaDTO dto = cancelarReserva.ejecutar(id);
        return new ReservaResponse(dto.id(), dto.fechaReserva(), dto.estado());
    }
}
