import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { SelectorTurnoComponent } from '../componentes/selector-turno.component';
import { ResumenPrecioComponent } from '../componentes/resumen-precio.component';
import { ConsultarCuposUseCase } from '../../aplicacion/casos-uso/consultar-cupos.usecase';
import { ConfirmarReservaUseCase } from '../../aplicacion/casos-uso/confirmar-reserva.usecase';
import { CrearReservaUseCase } from '../../aplicacion/casos-uso/crear-reserva.usecase';

@Component({
  selector: 'app-crear-reserva-page',
  standalone: true,
  imports: [CommonModule, SelectorTurnoComponent, ResumenPrecioComponent],
  template: `
    <h2>Crear reserva</h2>

    <app-selector-turno (turnoSeleccionado)="onTurno($event)"></app-selector-turno>

    <div *ngIf="mensaje" class="msg">{{ mensaje }}</div>

    <app-resumen-precio
      *ngIf="turnoSeleccionado"
      [turnoTexto]="turnoSeleccionado.toLocaleString()"
      [precioTexto]="precioTexto">
    </app-resumen-precio>

    <div style="margin-top: 12px;">
      <button type="button" (click)="crear()" [disabled]="!turnoSeleccionado || creando">
        {{ creando ? 'Creando...' : 'Crear reserva' }}
      </button>
    </div>
  `,
  styles: [`
    .msg { margin: 10px 0; color: #444; }
    button { padding:8px 12px; cursor:pointer; }
  `]
})
export class CrearReservaPage {
  turnoSeleccionado?: Date;
  precioTexto = '-';
  mensaje = '';
  creando = false;

  constructor(
    private readonly consultarCupos: ConsultarCuposUseCase,
    private readonly confirmar: ConfirmarReservaUseCase,
    private readonly crearReserva: CrearReservaUseCase,
    private readonly router: Router
  ) {}

  onTurno(fecha: Date): void {
    this.turnoSeleccionado = fecha;
    const cupos = this.consultarCupos.ejecutar(fecha);
    if (!cupos.disponible) {
      this.mensaje = cupos.mensaje ?? 'No hay cupos';
      this.precioTexto = '-';
      return;
    }

    const conf = this.confirmar.ejecutar(fecha);
    this.mensaje = conf.mensaje;
    this.precioTexto = conf.precio.formatear();
  }

  crear(): void {
    if (!this.turnoSeleccionado) return;
    this.creando = true;
    this.mensaje = '';

    this.crearReserva.ejecutar({ fechaReserva: this.turnoSeleccionado }).subscribe({
      next: (vm) => {
        this.creando = false;
        this.router.navigate(['/reservas/estado', vm.id]);
      },
      error: (err) => {
        this.creando = false;
        this.mensaje = err?.error?.message ?? err?.message ?? 'Error al crear reserva';
      }
    });
  }
}
