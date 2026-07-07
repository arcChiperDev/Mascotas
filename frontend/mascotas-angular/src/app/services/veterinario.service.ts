import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../environments/environment';
import { Veterinario, VeterinarioRequest } from '../models/veterinario.model';

@Injectable({
  providedIn: 'root'
})
export class VeterinarioService {
  private readonly baseUrl = `${environment.apiUrl}/veterinarios`;

  constructor(private http: HttpClient) {
  }

  findAll(): Observable<Veterinario[]> {
    return this.http.get<Veterinario[]>(this.baseUrl);
  }

  create(veterinario: VeterinarioRequest): Observable<Veterinario> {
    return this.http.post<Veterinario>(this.baseUrl, veterinario);
  }

  update(id: number, veterinario: VeterinarioRequest): Observable<Veterinario> {
    return this.http.put<Veterinario>(`${this.baseUrl}/${id}`, veterinario);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
