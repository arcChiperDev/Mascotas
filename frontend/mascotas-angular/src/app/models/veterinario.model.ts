export interface Veterinario {
  id: number;
  nombre: string;
  especialidad: string;
  telefono: string;
  correo: string;
}

export interface VeterinarioRequest {
  nombre: string;
  especialidad: string;
  telefono: string;
  correo: string;
}
