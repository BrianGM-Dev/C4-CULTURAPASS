import { Injectable } from '@angular/core';
import { map, Observable } from 'rxjs';
import { CmdCrearReserva } from '../dto/cmd-crear-reserva';
import { ReservaVM } from '../dto/reserva-vm';
import { PoliticaCupos } from '../../dominio/servicios/politica-cupos';
import { ReservasApiService } from '../../infraestructura/http/reservas-api.service';

@Injectable({ providedIn: 'root' })
export class CrearReservaUseCase {
  private readonly politica = new PoliticaCupos();

  constructor(private readonly api: ReservasApiService) {}

  ejecutar(cmd: CmdCrearReserva): Observable<ReservaVM> {
    this.politica.validarFecha(cmd.fechaReserva);

    return this.api.crearReserva({
      fechaReserva: this.toLocalIso(cmd.fechaReserva)
    }).pipe(
      map(r => ({
        id: r.id,
        fechaReservaIso: r.fechaReserva,
        estado: r.estado,
        fechaReservaTexto: this.formatoBonito(r.fechaReserva)
      }))
    );
  }

  private toLocalIso(d: Date): string {
    // backend PoC espera "yyyy-MM-ddTHH:mm:ss" (sin zona)
    const pad = (n: number) => String(n).padStart(2, '0');
    return `${d.getFullYear()}-${pad(d.getMonth()+1)}-${pad(d.getDate())}T${pad(d.getHours())}:${pad(d.getMinutes())}:${pad(d.getSeconds())}`;
  }

  private formatoBonito(iso: string): string {
    const d = new Date(iso);
    return d.toLocaleString();
  }
}
