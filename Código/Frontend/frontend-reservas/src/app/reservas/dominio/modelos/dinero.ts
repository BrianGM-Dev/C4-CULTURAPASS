export class Dinero {
  constructor(
    public readonly monto: number,
    public readonly moneda: 'PEN' | 'USD' = 'PEN'
  ) {
    if (!Number.isFinite(monto) || monto < 0) {
      throw new Error('El monto debe ser un número >= 0');
    }
  }

  formatear(): string {
    const symbol = this.moneda === 'PEN' ? 'S/' : '$';
    return `${symbol} ${this.monto.toFixed(2)}`;
  }
}
