import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../environments/environment';
import { Cita, CitaRequest } from '../models/cita.model';

@Injectable({
  providedIn: 'root'
})
export class CitaService {
  private readonly baseUrl = `${environment.apiUrl}/citas`;

  constructor(private http: HttpClient) {
  }

  findAll(): Observable<Cita[]> {
    return this.http.get<Cita[]>(this.baseUrl);
  }

  create(cita: CitaRequest): Observable<Cita> {
    return this.http.post<Cita>(this.baseUrl, cita);
  }

  update(id: number, cita: CitaRequest): Observable<Cita> {
    return this.http.put<Cita>(`${this.baseUrl}/${id}`, cita);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
