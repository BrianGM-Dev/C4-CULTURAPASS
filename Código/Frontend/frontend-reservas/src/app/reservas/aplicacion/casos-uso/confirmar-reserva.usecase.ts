import { Injectable } from '@angular/core';
import { PoliticaPrecios } from '../../dominio/servicios/politica-precios';
import { Dinero } from '../../dominio/modelos/dinero';

@Injectable({ providedIn: 'root' })
export class ConfirmarReservaUseCase {
  private readonly politicaPrecios = new PoliticaPrecios();

  ejecutar(fechaReserva: Date): { precio: Dinero; mensaje: string } {
    const precio = this.politicaPrecios.calcularPrecio(fechaReserva);
    return {
      precio,
      mensaje: `Precio estimado: ${precio.formatear()}`
    };
  }
}
