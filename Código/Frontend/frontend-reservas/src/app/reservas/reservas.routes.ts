import { Routes } from '@angular/router';
import { CrearReservaPage } from './ui/paginas/crear-reserva.page';
import { EstadoReservaPage } from './ui/paginas/estado-reserva.page';

export const reservasRoutes: Routes = [
  { path: 'reservas/crear', component: CrearReservaPage },
  { path: 'reservas/estado/:id', component: EstadoReservaPage },
];
