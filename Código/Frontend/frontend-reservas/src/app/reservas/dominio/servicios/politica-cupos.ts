export class PoliticaCupos {

  validarFecha(fecha: Date): void {
    const ahora = new Date();
    if (fecha.getTime() < ahora.getTime()) {
      throw new Error('No se puede reservar en una fecha pasada.');
    }
  }
}
