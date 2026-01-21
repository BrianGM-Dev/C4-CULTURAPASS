import { Inject, Injectable, InjectionToken } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export const RESERVAS_API_BASE_URL = new InjectionToken<string>('RESERVAS_API_BASE_URL', {
  providedIn: 'root',
  factory: () => '' 
});

export interface CrearReservaApiRequest {
  fechaReserva: string;
}

export interface ReservaApiResponse {
  id: string;
  fechaReserva: string;
  estado: string;
}

@Injectable({ providedIn: 'root' })
export class ReservasApiService {
  constructor(
    private readonly http: HttpClient,
    @Inject(RESERVAS_API_BASE_URL) private readonly baseUrl: string
  ) {}

  crearReserva(req: CrearReservaApiRequest): Observable<ReservaApiResponse> {
    return this.http.post<ReservaApiResponse>(`${this.baseUrl}/reservas`, req);
  }

  cancelarReserva(id: string): Observable<ReservaApiResponse> {
    return this.http.post<ReservaApiResponse>(`${this.baseUrl}/reservas/${id}/cancelar`, {});
  }
}
