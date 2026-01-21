import { Dinero } from '../modelos/dinero';

export class PoliticaPrecios {

  calcularPrecio(fecha: Date): Dinero {
    const hora = fecha.getHours();
    // ejemplo: mañana más barato
    const monto = hora < 12 ? 30 : 40;
    return new Dinero(monto, 'PEN');
  }
}
