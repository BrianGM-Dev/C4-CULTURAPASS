export type EstadoReserva = 'CREADA' | 'CANCELADA';

export class Reserva {
  constructor(
    public readonly id: string,
    public readonly fechaReserva: Date,
    public readonly estado: EstadoReserva
  ) {}
}
