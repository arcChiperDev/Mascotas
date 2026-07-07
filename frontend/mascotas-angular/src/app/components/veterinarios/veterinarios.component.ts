import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink, RouterLinkActive } from '@angular/router';

import { AuthService } from '../../services/auth.service';
import { VeterinarioService } from '../../services/veterinario.service';
import { Veterinario, VeterinarioRequest } from '../../models/veterinario.model';

@Component({
  selector: 'app-veterinarios',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink, RouterLinkActive],
  templateUrl: './veterinarios.component.html',
  styleUrl: './veterinarios.component.css'
})
export class VeterinariosComponent implements OnInit {
  veterinarios: Veterinario[] = [];
  form: VeterinarioRequest = this.getEmptyForm();
  editingId: number | null = null;
  loading = false;
  saving = false;
  errorMessage = '';
  successMessage = '';

  constructor(
    private veterinarioService: VeterinarioService,
    public authService: AuthService
  ) {
  }

  ngOnInit(): void {
    this.loadVeterinarios();
  }

  loadVeterinarios(): void {
    this.loading = true;
    this.errorMessage = '';

    this.veterinarioService.findAll().subscribe({
      next: (veterinarios) => {
        this.veterinarios = veterinarios;
        this.loading = false;
      },
      error: () => {
        this.errorMessage = 'No se pudieron cargar los veterinarios.';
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

    if (!this.form.especialidad.trim()) {
      this.errorMessage = 'La especialidad es obligatoria.';
      return;
    }

    this.saving = true;

    const request: VeterinarioRequest = {
      nombre: this.form.nombre.trim(),
      especialidad: this.form.especialidad.trim(),
      telefono: this.form.telefono?.trim() || '',
      correo: this.form.correo?.trim() || ''
    };

    const operation = this.editingId === null
      ? this.veterinarioService.create(request)
      : this.veterinarioService.update(this.editingId, request);

    operation.subscribe({
      next: () => {
        this.successMessage = this.editingId === null
          ? 'Veterinario creado correctamente.'
          : 'Veterinario actualizado correctamente.';
        this.cancelEdit();
        this.loadVeterinarios();
        this.saving = false;
      },
      error: () => {
        this.errorMessage = 'No se pudo guardar el veterinario.';
        this.saving = false;
      }
    });
  }

  edit(veterinario: Veterinario): void {
    this.editingId = veterinario.id;
    this.form = {
      nombre: veterinario.nombre,
      especialidad: veterinario.especialidad,
      telefono: veterinario.telefono,
      correo: veterinario.correo
    };
    this.successMessage = '';
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  delete(id: number): void {
    const confirmed = confirm('¿Seguro que deseas eliminar este veterinario?');
    if (!confirmed) {
      return;
    }

    this.errorMessage = '';
    this.successMessage = '';

    this.veterinarioService.delete(id).subscribe({
      next: () => {
        this.successMessage = 'Veterinario eliminado correctamente.';
        this.loadVeterinarios();
      },
      error: () => {
        this.errorMessage = 'No se pudo eliminar el veterinario.';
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

  private getEmptyForm(): VeterinarioRequest {
    return {
      nombre: '',
      especialidad: '',
      telefono: '',
      correo: ''
    };
  }
}
