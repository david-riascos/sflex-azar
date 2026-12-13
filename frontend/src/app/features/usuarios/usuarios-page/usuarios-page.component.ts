import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { trigger, transition, style, animate } from '@angular/animations';
import { Usuario, UsuarioRequest } from '../../../core/models/usuario.model';
import { UsuarioService } from '../../../core/services/usuario.service';
import { ListaUsuariosComponent } from '../lista-usuarios/lista-usuarios.component';
import { UsuariosAdminComponent } from '../usuarios-admin/usuarios-admin.component';

@Component({
  selector: 'app-usuarios-page',
  standalone: true,
  imports: [CommonModule, ListaUsuariosComponent, UsuariosAdminComponent],
  templateUrl: './usuarios-page.component.html',
  styleUrl: './usuarios-page.component.scss',
  animations: [
    trigger('fadeIn', [
      transition(':enter', [
        style({ opacity: 0, transform: 'translateY(-6px)' }),
        animate('250ms ease-out', style({ opacity: 1, transform: 'translateY(0)' }))
      ])
    ])
  ]
})
export class UsuariosPageComponent implements OnInit {
  private readonly usuarioService = inject(UsuarioService);

  /** Listado completo de usuarios traído del backend. */
  usuarios: Usuario[] = [];

  /** Edad máxima entre todos los usuarios, consultada al backend. */
  edadMaxima: number | null = null;

  /** Nombre actualmente seleccionado en la lista (ejercicio de filtro). */
  nombreSeleccionadoActual: string | null = null;

  /** Edad del usuario seleccionado. */
  edadSeleccionada: number | null = null;

  ngOnInit(): void {
    this.cargarDatos();
  }

  private cargarDatos(): void {
    this.usuarioService.listar().subscribe(usuarios => (this.usuarios = usuarios));
    this.usuarioService.obtenerEdadMaxima().subscribe({
      next: edad => (this.edadMaxima = edad),
      error: () => (this.edadMaxima = null)
    });
  }

  onNombreSeleccionado(nombre: string): void {
    const encontrado = this.usuarios.find(usuario => usuario.nombre === nombre);
    this.nombreSeleccionadoActual = nombre;
    this.edadSeleccionada = encontrado ? encontrado.edad : null;
  }

  onCrear(datos: UsuarioRequest): void {
    this.usuarioService.crear(datos).subscribe(() => this.cargarDatos());
  }

  onActualizar(evento: { id: number; datos: UsuarioRequest }): void {
    this.usuarioService.actualizar(evento.id, evento.datos).subscribe(() => this.cargarDatos());
  }

  onEliminar(id: number): void {
    this.usuarioService.eliminar(id).subscribe(() => this.cargarDatos());
  }
}
