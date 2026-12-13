import { Component, EventEmitter, Input, OnChanges, Output, SimpleChanges, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Usuario, UsuarioRequest } from '../../../core/models/usuario.model';

@Component({
  selector: 'app-usuario-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './usuario-form.component.html',
  styleUrl: './usuario-form.component.scss'
})
export class UsuarioFormComponent implements OnChanges {
  /** Usuario a editar. Si es null, el formulario trabaja en modo "crear". */
  @Input() usuarioEditar: Usuario | null = null;

  @Output() crear = new EventEmitter<UsuarioRequest>();
  @Output() actualizar = new EventEmitter<{ id: number; datos: UsuarioRequest }>();
  @Output() cancelar = new EventEmitter<void>();

  private readonly fb = inject(FormBuilder);

  formulario = this.fb.nonNullable.group({
    nombre: ['', [Validators.required]],
    edad: [null as number | null, [Validators.required, Validators.min(1)]]
  });

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['usuarioEditar']) {
      if (this.usuarioEditar) {
        this.formulario.setValue({
          nombre: this.usuarioEditar.nombre,
          edad: this.usuarioEditar.edad
        });
      } else {
        this.formulario.reset({ nombre: '', edad: null });
      }
    }
  }

  get estaEditando(): boolean {
    return this.usuarioEditar !== null;
  }

  guardar(): void {
    if (this.formulario.invalid) {
      return;
    }

    const datos: UsuarioRequest = {
      nombre: this.formulario.getRawValue().nombre,
      edad: this.formulario.getRawValue().edad!
    };

    if (this.estaEditando) {
      this.actualizar.emit({ id: this.usuarioEditar!.id, datos });
    } else {
      this.crear.emit(datos);
      this.formulario.reset({ nombre: '', edad: null });
    }
  }

  cancelarEdicion(): void {
    this.cancelar.emit();
  }
}
