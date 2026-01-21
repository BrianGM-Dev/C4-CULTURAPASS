import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';

@Component({
  selector: 'app-estado-reserva-page',
  standalone: true,
  imports: [CommonModule, RouterLink],
  template: `
    <h2>Estado de la reserva</h2>

    <div class="box">
      <div><strong>ID:</strong> {{ id }}</div>
      <div class="hint">
        PoC: para consultar estado real, crea un endpoint GET en backend y conéctalo aquí.
      </div>
    </div>

    <a routerLink="/reservas/crear">Crear otra reserva</a>
  `,
  styles: [`
    .box { border:1px solid #ddd; border-radius: 10px; padding: 12px; width: 520px; margin: 10px 0; }
    .hint { margin-top: 10px; color:#555; font-size: 13px; }
  `]
})
export class EstadoReservaPage {
  id = '';

  constructor(route: ActivatedRoute) {
    this.id = route.snapshot.paramMap.get('id') ?? '';
  }
}
