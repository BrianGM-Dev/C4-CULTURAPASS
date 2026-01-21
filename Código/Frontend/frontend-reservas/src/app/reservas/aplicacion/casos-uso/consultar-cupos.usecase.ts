import { Injectable } from '@angular/core';
import { PoliticaCupos } from '../../dominio/servicios/politica-cupos';


@Injectable({ providedIn: 'root' })
export class ConsultarCuposUseCase {
  private readonly politica = new PoliticaCupos();

  ejecutar(fecha: Date): { disponible: boolean; mensaje?: string } {
    try {
      this.politica.validarFecha(fecha);
      return { disponible: true };
    } catch (e: any) {
      return { disponible: false, mensaje: e?.message ?? 'No disponible' };
    }
  }
}
