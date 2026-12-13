export interface Usuario {
  id: number;
  nombre: string;
  edad: number;
}

/** Forma de los datos enviados al crear o actualizar un usuario (sin id). */
export interface UsuarioRequest {
  nombre: string;
  edad: number;
}
