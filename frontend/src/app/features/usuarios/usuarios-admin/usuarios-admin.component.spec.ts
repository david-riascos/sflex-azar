import { ComponentFixture, TestBed } from '@angular/core/testing';
import { NoopAnimationsModule } from '@angular/platform-browser/animations';

import { UsuariosAdminComponent } from './usuarios-admin.component';
import { Usuario } from '../../../core/models/usuario.model';

describe('UsuariosAdminComponent', () => {
  let component: UsuariosAdminComponent;
  let fixture: ComponentFixture<UsuariosAdminComponent>;

  const usuario: Usuario = { id: 1, nombre: 'Daniel', edad: 25 };

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [UsuariosAdminComponent, NoopAnimationsModule]
    }).compileComponents();

    fixture = TestBed.createComponent(UsuariosAdminComponent);
    component = fixture.componentInstance;
    component.usuarios = [usuario];
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('muestra los nombres en Title Case en la tabla (primera letra mayúscula)', () => {
    const celdas = fixture.nativeElement.querySelectorAll('td');
    expect(celdas[0].textContent.trim()).toBe('Daniel');
  });

  it('editar() pone al usuario en modo edición', () => {
    component.editar(usuario);
    expect(component.usuarioEnEdicion).toEqual(usuario);
  });

  it('cancelarEdicion() limpia el usuario en edición', () => {
    component.editar(usuario);
    component.cancelarEdicion();
    expect(component.usuarioEnEdicion).toBeNull();
  });

  it('onCrear() reenvía el evento "crear" del formulario hacia el padre', () => {
    const crearSpy = jasmine.createSpy('crear');
    component.crear.subscribe(crearSpy);

    component.onCrear({ nombre: 'Ana', edad: 25 });

    expect(crearSpy).toHaveBeenCalledWith({ nombre: 'Ana', edad: 25 });
  });

  it('onActualizar() reenvía el evento al padre y sale del modo edición', () => {
    const actualizarSpy = jasmine.createSpy('actualizar');
    component.actualizar.subscribe(actualizarSpy);
    component.editar(usuario);

    component.onActualizar({ id: 1, datos: { nombre: 'Daniel', edad: 26 } });

    expect(actualizarSpy).toHaveBeenCalledWith({ id: 1, datos: { nombre: 'Daniel', edad: 26 } });
    expect(component.usuarioEnEdicion).toBeNull();
  });

  it('solicitarEliminar() no elimina de inmediato: solo marca el usuario pendiente de confirmación', () => {
    const eliminarSpy = jasmine.createSpy('eliminar');
    component.eliminar.subscribe(eliminarSpy);

    component.solicitarEliminar(usuario);

    expect(component.usuarioAEliminar).toEqual(usuario);
    expect(eliminarSpy).not.toHaveBeenCalled();
  });

  it('el modal de confirmación se muestra en el DOM solo después de solicitarEliminar()', () => {
    expect(fixture.nativeElement.querySelector('.modal-overlay')).toBeNull();

    component.solicitarEliminar(usuario);
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelector('.modal-overlay')).not.toBeNull();
  });

  it('cancelarEliminar() cierra el modal sin eliminar', () => {
    const eliminarSpy = jasmine.createSpy('eliminar');
    component.eliminar.subscribe(eliminarSpy);

    component.solicitarEliminar(usuario);
    component.cancelarEliminar();

    expect(component.usuarioAEliminar).toBeNull();
    expect(eliminarSpy).not.toHaveBeenCalled();
  });

  it('confirmarEliminar() emite el id y cierra el modal', () => {
    const eliminarSpy = jasmine.createSpy('eliminar');
    component.eliminar.subscribe(eliminarSpy);

    component.solicitarEliminar(usuario);
    component.confirmarEliminar();

    expect(eliminarSpy).toHaveBeenCalledWith(1);
    expect(component.usuarioAEliminar).toBeNull();
  });

  it('confirmarEliminar() también sale del modo edición si se elimina al usuario que se estaba editando', () => {
    component.editar(usuario);
    component.solicitarEliminar(usuario);

    component.confirmarEliminar();

    expect(component.usuarioEnEdicion).toBeNull();
  });

  it('confirmarEliminar() no hace nada si no hay usuario pendiente', () => {
    const eliminarSpy = jasmine.createSpy('eliminar');
    component.eliminar.subscribe(eliminarSpy);

    component.confirmarEliminar();

    expect(eliminarSpy).not.toHaveBeenCalled();
  });
});
