import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink, RouterLinkActive } from '@angular/router';

import { AuthService } from '../../services/auth.service';
import { MascotaService } from '../../services/mascota.service';
import { Mascota, MascotaRequest } from '../../models/mascota.model';

@Component({
  selector: 'app-mascotas',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink, RouterLinkActive],
  templateUrl: './mascotas.component.html',
  styleUrl: './mascotas.component.css'
})
export class MascotasComponent implements OnInit {
  mascotas: Mascota[] = [];
  form: MascotaRequest = this.getEmptyForm();
  editingId: number | null = null;
  loading = false;
  saving = false;
  errorMessage = '';
  successMessage = '';

  constructor(
    private mascotaService: MascotaService,
    public authService: AuthService
  ) {
  }

  ngOnInit(): void {
    this.loadMascotas();
  }

  loadMascotas(): void {
    this.loading = true;
    this.errorMessage = '';

    this.mascotaService.findAll().subscribe({
      next: (mascotas) => {
        this.mascotas = mascotas;
        this.loading = false;
      },
      error: () => {
        this.errorMessage = 'No se pudieron cargar las mascotas.';
        this.loading = false;
      }
    });
  }

  save(): void {
    this.errorMessage = '';
    this.successMessage = '';

    if (!this.form.nombre.trim()) {
      this.errorMessage = 'El nombre es obligatorio.';
      return;
    }

    if (this.form.edad < 0) {
      this.errorMessage = 'La edad no puede ser negativa.';
      return;
    }

    this.saving = true;

    const request: MascotaRequest = {
      nombre: this.form.nombre.trim(),
      edad: Number(this.form.edad),
      observaciones: this.form.observaciones?.trim() || ''
    };

    const operation = this.editingId === null
      ? this.mascotaService.create(request)
      : this.mascotaService.update(this.editingId, request);

    operation.subscribe({
      next: () => {
        this.successMessage = this.editingId === null
          ? 'Mascota creada correctamente.'
          : 'Mascota actualizada correctamente.';
        this.cancelEdit();
        this.loadMascotas();
        this.saving = false;
      },
      error: () => {
        this.errorMessage = 'No se pudo guardar la mascota.';
        this.saving = false;
      }
    });
  }

  edit(mascota: Mascota): void {
    this.editingId = mascota.id;
    this.form = {
      nombre: mascota.nombre,
      edad: mascota.edad,
      observaciones: mascota.observaciones
    };
    this.successMessage = '';
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  delete(id: number): void {
    const confirmed = confirm('¿Seguro que deseas eliminar esta mascota?');
    if (!confirmed) {
      return;
    }

    this.errorMessage = '';
    this.successMessage = '';

    this.mascotaService.delete(id).subscribe({
      next: () => {
        this.successMessage = 'Mascota eliminada correctamente.';
        this.loadMascotas();
      },
      error: () => {
        this.errorMessage = 'No se pudo eliminar la mascota.';
      }
    });
  }

  cancelEdit(): void {
    this.editingId = null;
    this.form = this.getEmptyForm();
  }

  logout(): void {
    this.authService.logout();
  }

  private getEmptyForm(): MascotaRequest {
    return {
      nombre: '',
      edad: 0,
      observaciones: ''
    };
  }
}
