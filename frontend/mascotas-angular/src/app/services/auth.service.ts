import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable, tap } from 'rxjs';

import { environment } from '../../environments/environment';
import { LoginRequest, LoginResponse } from '../models/auth.model';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private readonly tokenKey = 'mascotas_token';
  private readonly usernameKey = 'mascotas_username';
  private readonly expiresAtKey = 'mascotas_expires_at';

  constructor(
    private http: HttpClient,
    private router: Router
  ) {
  }

  login(credentials: LoginRequest): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${environment.apiUrl}/auth/login`, credentials).pipe(
      tap((response) => {
        localStorage.setItem(this.tokenKey, response.token);
        localStorage.setItem(this.usernameKey, response.username);
        localStorage.setItem(this.expiresAtKey, String(Date.now() + response.expiresInMs));
      })
    );
  }

  logout(): void {
    this.clearSession();
    this.router.navigate(['/login']);
  }

  clearSession(): void {
    localStorage.removeItem(this.tokenKey);
    localStorage.removeItem(this.usernameKey);
    localStorage.removeItem(this.expiresAtKey);
  }

  getToken(): string | null {
    if (this.isSessionExpired()) {
      this.clearSession();
      return null;
    }

    return localStorage.getItem(this.tokenKey);
  }

  getUsername(): string | null {
    return localStorage.getItem(this.usernameKey);
  }

  isLoggedIn(): boolean {
    return !!this.getToken();
  }

  private isSessionExpired(): boolean {
    const expiresAt = Number(localStorage.getItem(this.expiresAtKey));
    if (!expiresAt) {
      return false;
    }

    return Date.now() >= expiresAt;
  }
}
