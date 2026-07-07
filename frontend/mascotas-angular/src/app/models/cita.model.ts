export interface Cita {
  id: number;
  mascotaId: number;
  veterinarioId: number;
  fecha: string;
  hora: string;
  motivo: string;
}

export interface CitaRequest {
  mascotaId: number;
  veterinarioId: number;
  fecha: string;
  hora: string;
  motivo: string;
}
