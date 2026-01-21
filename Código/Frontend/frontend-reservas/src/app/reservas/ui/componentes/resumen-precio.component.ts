import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-resumen-precio',
  standalone: true,
  template: `
    <div class="box">
      <div class="title">Resumen</div>
      <div class="row"><span>Turno:</span><strong>{{ turnoTexto }}</strong></div>
      <div class="row"><span>Precio:</span><strong>{{ precioTexto }}</strong></div>
    </div>
  `,
  styles: [`
    .box { border:1px solid #ddd; border-radius: 10px; padding: 12px; width: 360px; }
    .title { font-weight: 700; margin-bottom: 10px; }
    .row { display:flex; justify-content: space-between; margin: 6px 0; }
  `]
})
export class ResumenPrecioComponent {
  @Input() turnoTexto = '-';
  @Input() precioTexto = '-';
}
