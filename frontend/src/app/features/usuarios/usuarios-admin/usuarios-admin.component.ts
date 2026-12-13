import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { trigger, transition, style, animate } from '@angular/animations';
import { Usuario, UsuarioRequest } from '../../../core/models/usuario.model';
import { UsuarioFormComponent } from '../usuario-form/usuario-form.component';

@Component({
  selector: 'app-usuarios-admin',
  standalone: true,
  imports: [CommonModule, UsuarioFormComponent],
  templateUrl: './usuarios-admin.component.html',
  styleUrl: './usuarios-admin.component.scss',
  animations: [
    trigger('filaAnimation', [
      transition(':enter', [
        style({ opacity: 0 }),
        animate('150ms ease-out', style({ opacity: 1 }))
      ]),
      transition(':leave', [
        animate('150ms ease-in', style({ opacity: 0 }))
      ])
    ]),
    trigger('overlayAnimation', [
      transition(':enter', [
        style({ opacity: 0 }),
        animate('150ms ease-out', style({ opacity: 1 }))
      ]),
      transition(':leave', [
        animate('150ms ease-in', style({ opacity: 0 }))
      ])
    ]),
    trigger('modalAnimation', [
      transition(':enter', [
        style({ opacity: 0, transform: 'scale(0.92) translateY(8px)' }),
        animate('180ms ease-out', style({ opacity: 1, transform: 'scale(1) translateY(0)' }))
      ])
    ])
  ]
})
export class UsuariosAdminComponent {
  @Input() usuarios: Usuario[] = [];

  @Output() crear = new EventEmitter<UsuarioRequest>();
  @Output() actualizar = new EventEmitter<{ id: number; datos: UsuarioRequest }>();
  @Output() eliminar = new EventEmitter<number>();

  usuarioEnEdicion: Usuario | null = null;

  /** Usuario pendiente de confirmación antes de eliminarlo. */
  usuarioAEliminar: Usuario | null = null;

  editar(usuario: Usuario): void {
    this.usuarioEnEdicion = usuario;
  }

  cancelarEdicion(): void {
    this.usuarioEnEdicion = null;
  }

  onCrear(datos: UsuarioRequest): void {
    this.crear.emit(datos);
  }

  onActualizar(evento: { id: number; datos: UsuarioRequest }): void {
    this.actualizar.emit(evento);
    this.usuarioEnEdicion = null;
  }

  solicitarEliminar(usuario: Usuario): void {
    this.usuarioAEliminar = usuario;
  }

  cancelarEliminar(): void {
    this.usuarioAEliminar = null;
  }

  confirmarEliminar(): void {
    if (!this.usuarioAEliminar) {
      return;
    }

    const id = this.usuarioAEliminar.id;
    this.eliminar.emit(id);

    if (this.usuarioEnEdicion?.id === id) {
      this.usuarioEnEdicion = null;
    }
    this.usuarioAEliminar = null;
  }
}
