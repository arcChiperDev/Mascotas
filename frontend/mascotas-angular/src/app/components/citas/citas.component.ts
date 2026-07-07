import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink, RouterLinkActive } from '@angular/router';

import { AuthService } from '../../services/auth.service';
import { CitaService } from '../../services/cita.service';
import { MascotaService } from '../../services/mascota.service';
import { VeterinarioService } from '../../services/veterinario.service';
import { Cita, CitaRequest } from '../../models/cita.model';
import { Mascota } from '../../models/mascota.model';
import { Veterinario } from '../../models/veterinario.model';

@Component({
  selector: 'app-citas',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink, RouterLinkActive],
  templateUrl: './citas.component.html',
  styleUrl: './citas.component.css'
})
export class CitasComponent implements OnInit {
  citas: Cita[] = [];
  mascotas: Mascota[] = [];
  veterinarios: Veterinario[] = [];
  form: CitaRequest = this.getEmptyForm();
  editingId: number | null = null;
  loading = false;
  saving = false;
  errorMessage = '';
  successMessage = '';

  constructor(
    private citaService: CitaService,
    private mascotaService: MascotaService,
    private veterinarioService: VeterinarioService,
    public authService: AuthService
  ) {
  }

  ngOnInit(): void {
    this.loadCombos();
    this.loadCitas();
  }

  loadCombos(): void {
    this.mascotaService.findAll().subscribe({
      next: (mascotas) => {
        this.mascotas = mascotas;
      },
      error: () => {
        this.errorMessage = 'No se pudieron cargar las mascotas.';
      }
    });

    this.veterinarioService.findAll().subscribe({
      next: (veterinarios) => {
        this.veterinarios = veterinarios;
      },
      error: () => {
        this.errorMessage = 'No se pudieron cargar los veterinarios.';
      }
    });
  }

  loadCitas(): void {
    this.loading = true;
    this.errorMessage = '';

    this.citaService.findAll().subscribe({
      next: (citas) => {
        this.citas = citas;
        this.loading = false;
      },
      error: () => {
        this.errorMessage = 'No se pudieron cargar las citas.';
        this.loading = false;
      }
    });
  }

  save(): void {
    this.errorMessage = '';
    this.successMessage = '';

    if (this.form.mascotaId <= 0) {
      this.errorMessage = 'Selecciona una mascota.';
      return;
    }

    if (this.form.veterinarioId <= 0) {
      this.errorMessage = 'Selecciona un veterinario.';
      return;
    }

    if (!this.form.fecha) {
      this.errorMessage = 'La fecha es obligatoria.';
      return;
    }

    if (!this.form.hora) {
      this.errorMessage = 'La hora es obligatoria.';
      return;
    }

    if (!this.form.motivo.trim()) {
      this.errorMessage = 'El motivo es obligatorio.';
      return;
    }

    this.saving = true;

    const request: CitaRequest = {
      mascotaId: Number(this.form.mascotaId),
      veterinarioId: Number(this.form.veterinarioId),
      fecha: this.form.fecha,
      hora: this.form.hora,
      motivo: this.form.motivo.trim()
    };

    const operation = this.editingId === null
      ? this.citaService.create(request)
      : this.citaService.update(this.editingId, request);

    operation.subscribe({
      next: () => {
        this.successMessage = this.editingId === null
          ? 'Cita creada correctamente.'
          : 'Cita actualizada correctamente.';
        this.cancelEdit();
        this.loadCitas();
        this.saving = false;
      },
      error: () => {
        this.errorMessage = 'No se pudo guardar la cita.';
        this.saving = false;
      }
    });
  }

  edit(cita: Cita): void {
    this.editingId = cita.id;
    this.form = {
      mascotaId: cita.mascotaId,
      veterinarioId: cita.veterinarioId,
      fecha: cita.fecha,
      hora: cita.hora,
      motivo: cita.motivo
    };
    this.successMessage = '';
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  delete(id: number): void {
    const confirmed = confirm('¿Seguro que deseas eliminar esta cita?');
    if (!confirmed) {
      return;
    }

    this.errorMessage = '';
    this.successMessage = '';

    this.citaService.delete(id).subscribe({
      next: () => {
        this.successMessage = 'Cita eliminada correctamente.';
        this.loadCitas();
      },
      error: () => {
        this.errorMessage = 'No se pudo eliminar la cita.';
      }
    });
  }

  cancelEdit(): void {
    this.editingId = null;
    this.form = this.getEmptyForm();
  }

  getNombreMascota(id: number): string {
    const mascota = this.mascotas.find((m) => m.id === id);
    return mascota ? mascota.nombre : `Mascota ${id}`;
  }

  getNombreVeterinario(id: number): string {
    const veterinario = this.veterinarios.find((v) => v.id === id);
    return veterinario ? veterinario.nombre : `Veterinario ${id}`;
  }

  logout(): void {
    this.authService.logout();
  }

  private getEmptyForm(): CitaRequest {
    return {
      mascotaId: 0,
      veterinarioId: 0,
      fecha: '',
      hora: '',
      motivo: ''
    };
  }
}
