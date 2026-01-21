import { Component, EventEmitter, Output } from '@angular/core';
import { FormControl, ReactiveFormsModule, Validators } from '@angular/forms';

@Component({
  selector: 'app-selector-turno',
  standalone: true,
  imports: [ReactiveFormsModule],
  template: `
    <label class="label">Fecha y hora del turno</label>
    <input type="datetime-local" [formControl]="ctrl" />
    <div class="hint" *ngIf="ctrl.invalid && ctrl.touched">Selecciona una fecha válida.</div>

    <button type="button" (click)="emitir()" [disabled]="ctrl.invalid">Continuar</button>
  `,
  styles: [`
    :host { display:block; gap:8px; }
    input { padding:8px; width: 280px; }
    button { margin-top:10px; padding:8px 12px; cursor:pointer; }
    .hint { color:#b00020; font-size: 12px; margin-top: 4px; }
    .label { display:block; margin-bottom: 6px; }
  `]
})
export class SelectorTurnoComponent {
  @Output() turnoSeleccionado = new EventEmitter<Date>();

  ctrl = new FormControl<string>('', { nonNullable: true, validators: [Validators.required] });

  emitir(): void {
    const value = this.ctrl.value;
    if (!value) return;
    const date = new Date(value);
    this.turnoSeleccionado.emit(date);
  }
}
