import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../environments/environment';
import { Mascota, MascotaRequest } from '../models/mascota.model';

@Injectable({
  providedIn: 'root'
})
export class MascotaService {
  private readonly baseUrl = `${environment.apiUrl}/mascotas`;

  constructor(private http: HttpClient) {
  }

  findAll(): Observable<Mascota[]> {
    return this.http.get<Mascota[]>(this.baseUrl);
  }

  create(mascota: MascotaRequest): Observable<Mascota> {
    return this.http.post<Mascota>(this.baseUrl, mascota);
  }

  update(id: number, mascota: MascotaRequest): Observable<Mascota> {
    return this.http.put<Mascota>(`${this.baseUrl}/${id}`, mascota);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
