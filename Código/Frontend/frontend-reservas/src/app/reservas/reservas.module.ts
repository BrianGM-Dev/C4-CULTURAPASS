import { NgModule } from '@angular/core';
import { RouterModule } from '@angular/router';
import { reservasRoutes } from './reservas.routes';

@NgModule({
  imports: [RouterModule.forChild(reservasRoutes)]
})
export class ReservasModule {}
