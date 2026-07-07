export interface Mascota {
  id: number;
  nombre: string;
  edad: number;
  observaciones: string;
}

export interface MascotaRequest {
  nombre: string;
  edad: number;
  observaciones: string;
}
