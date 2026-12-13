import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { trigger, transition, style, animate, query, stagger } from '@angular/animations';
import { Usuario } from '../../../core/models/usuario.model';

@Component({
  selector: 'app-lista-usuarios',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './lista-usuarios.component.html',
  styleUrl: './lista-usuarios.component.scss',
  animations: [
    trigger('listaAnimation', [
      transition('* => *', [
        query(':enter', [
          style({ opacity: 0, transform: 'translateY(8px)' }),
          stagger(40, animate('200ms ease-out', style({ opacity: 1, transform: 'translateY(0)' })))
        ], { optional: true })
      ])
    ])
  ]
})
export class ListaUsuariosComponent {
  /** Listado completo de usuarios recibido desde el componente padre. */
  @Input() usuarios: Usuario[] = [];

  /** Notifica al padre el nombre seleccionado por el usuario. */
  @Output() nombreSeleccionado = new EventEmitter<string>();

  /** Texto escrito en el input de filtro. */
  filtro = '';

  /** Nombre actualmente seleccionado, para resaltarlo en la lista. */
  nombreActivo: string | null = null;

  /** Devuelve solo los usuarios cuyo nombre contiene el texto del filtro (case insensitive). */
  get usuariosFiltrados(): Usuario[] {
    const texto = this.filtro.trim().toLowerCase();
    if (!texto) {
      return this.usuarios;
    }
    return this.usuarios.filter(usuario => usuario.nombre.toLowerCase().includes(texto));
  }

  seleccionar(nombre: string): void {
    this.nombreActivo = nombre;
    this.nombreSeleccionado.emit(nombre);
  }
}
