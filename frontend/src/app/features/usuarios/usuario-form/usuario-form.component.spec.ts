import { ComponentFixture, TestBed } from '@angular/core/testing';

import { UsuarioFormComponent } from './usuario-form.component';
import { Usuario } from '../../../core/models/usuario.model';

describe('UsuarioFormComponent', () => {
  let component: UsuarioFormComponent;
  let fixture: ComponentFixture<UsuarioFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [UsuarioFormComponent]
    }).compileComponents();

    fixture = TestBed.createComponent(UsuarioFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('empieza en modo "crear" (sin usuarioEditar)', () => {
    expect(component.estaEditando).toBeFalse();
    expect(component.formulario.value).toEqual({ nombre: '', edad: null });
  });

  it('el formulario es inválido si el nombre está vacío', () => {
    component.formulario.setValue({ nombre: '', edad: 20 });
    expect(component.formulario.invalid).toBeTrue();
  });

  it('el formulario es inválido si la edad es menor a 1', () => {
    component.formulario.setValue({ nombre: 'Ana', edad: 0 });
    expect(component.formulario.invalid).toBeTrue();
  });

  it('el formulario es válido con nombre no vacío y edad positiva', () => {
    component.formulario.setValue({ nombre: 'Ana', edad: 25 });
    expect(component.formulario.valid).toBeTrue();
  });

  it('guardar() no emite nada si el formulario es inválido', () => {
    const crearSpy = jasmine.createSpy('crear');
    component.crear.subscribe(crearSpy);

    component.formulario.setValue({ nombre: '', edad: null });
    component.guardar();

    expect(crearSpy).not.toHaveBeenCalled();
  });

  it('guardar() en modo crear emite "crear" con los datos y limpia el formulario', () => {
    const crearSpy = jasmine.createSpy('crear');
    component.crear.subscribe(crearSpy);

    component.formulario.setValue({ nombre: 'Ana', edad: 25 });
    component.guardar();

    expect(crearSpy).toHaveBeenCalledWith({ nombre: 'Ana', edad: 25 });
    expect(component.formulario.value).toEqual({ nombre: '', edad: null });
  });

  it('al recibir un usuarioEditar por @Input(), pasa a modo edición y precarga el formulario', () => {
    const usuario: Usuario = { id: 5, nombre: 'Carlos', edad: 30 };

    component.usuarioEditar = usuario;
    component.ngOnChanges({
      usuarioEditar: {
        currentValue: usuario,
        previousValue: null,
        firstChange: false,
        isFirstChange: () => false
      }
    });

    expect(component.estaEditando).toBeTrue();
    expect(component.formulario.value).toEqual({ nombre: 'Carlos', edad: 30 });
  });

  it('guardar() en modo edición emite "actualizar" con el id y los datos, sin limpiar el formulario', () => {
    const usuario: Usuario = { id: 5, nombre: 'Carlos', edad: 30 };
    const actualizarSpy = jasmine.createSpy('actualizar');
    component.actualizar.subscribe(actualizarSpy);

    component.usuarioEditar = usuario;
    component.ngOnChanges({
      usuarioEditar: {
        currentValue: usuario,
        previousValue: null,
        firstChange: false,
        isFirstChange: () => false
      }
    });

    component.formulario.patchValue({ edad: 31 });
    component.guardar();

    expect(actualizarSpy).toHaveBeenCalledWith({ id: 5, datos: { nombre: 'Carlos', edad: 31 } });
    expect(component.formulario.value).toEqual({ nombre: 'Carlos', edad: 31 });
  });

  it('al volver usuarioEditar a null, el formulario se limpia y vuelve a modo "crear"', () => {
    const usuario: Usuario = { id: 5, nombre: 'Carlos', edad: 30 };
    component.usuarioEditar = usuario;
    component.ngOnChanges({
      usuarioEditar: { currentValue: usuario, previousValue: null, firstChange: false, isFirstChange: () => false }
    });

    component.usuarioEditar = null;
    component.ngOnChanges({
      usuarioEditar: { currentValue: null, previousValue: usuario, firstChange: false, isFirstChange: () => false }
    });

    expect(component.estaEditando).toBeFalse();
    expect(component.formulario.value).toEqual({ nombre: '', edad: null });
  });

  it('cancelarEdicion() emite el evento "cancelar"', () => {
    const cancelarSpy = jasmine.createSpy('cancelar');
    component.cancelar.subscribe(cancelarSpy);

    component.cancelarEdicion();

    expect(cancelarSpy).toHaveBeenCalled();
  });
});
