import { ComponentFixture, TestBed } from '@angular/core/testing';
import { NoopAnimationsModule } from '@angular/platform-browser/animations';
import { Observable, of } from 'rxjs';

import { UsuariosPageComponent } from './usuarios-page.component';
import { UsuarioService } from '../../../core/services/usuario.service';
import { Usuario } from '../../../core/models/usuario.model';

describe('UsuariosPageComponent', () => {
  let component: UsuariosPageComponent;
  let fixture: ComponentFixture<UsuariosPageComponent>;
  let usuarioServiceSpy: jasmine.SpyObj<UsuarioService>;

  const usuarios: Usuario[] = [
    { id: 1, nombre: 'Ana', edad: 25 },
    { id: 2, nombre: 'Carlos', edad: 30 }
  ];

  beforeEach(async () => {
    usuarioServiceSpy = jasmine.createSpyObj('UsuarioService', [
      'listar', 'obtenerEdadMaxima', 'crear', 'actualizar', 'eliminar'
    ]);
    usuarioServiceSpy.listar.and.returnValue(of(usuarios));
    usuarioServiceSpy.obtenerEdadMaxima.and.returnValue(of(30));

    await TestBed.configureTestingModule({
      imports: [UsuariosPageComponent, NoopAnimationsModule],
      providers: [{ provide: UsuarioService, useValue: usuarioServiceSpy }]
    }).compileComponents();

    fixture = TestBed.createComponent(UsuariosPageComponent);
    component = fixture.componentInstance;
    fixture.detectChanges(); // dispara ngOnInit() -> cargarDatos()
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('en ngOnInit() pide el listado y la edad máxima al servicio', () => {
    expect(usuarioServiceSpy.listar).toHaveBeenCalled();
    expect(usuarioServiceSpy.obtenerEdadMaxima).toHaveBeenCalled();
    expect(component.usuarios).toEqual(usuarios);
    expect(component.edadMaxima).toBe(30);
  });

  it('si el backend falla al pedir la edad máxima, no rompe el componente', () => {
    usuarioServiceSpy.obtenerEdadMaxima.and.returnValue(
      new Observable<number>(subscriber => subscriber.error('fallo'))
    );
    const nuevoFixture = TestBed.createComponent(UsuariosPageComponent);
    expect(() => nuevoFixture.detectChanges()).not.toThrow();
    expect(nuevoFixture.componentInstance.edadMaxima).toBeNull();
  });

  it('onNombreSeleccionado() busca la edad del usuario seleccionado en el listado ya cargado', () => {
    component.onNombreSeleccionado('Carlos');

    expect(component.nombreSeleccionadoActual).toBe('Carlos');
    expect(component.edadSeleccionada).toBe(30);
  });

  it('onNombreSeleccionado() con un nombre inexistente deja la edad en null', () => {
    component.onNombreSeleccionado('Nadie');

    expect(component.edadSeleccionada).toBeNull();
  });

  it('onCrear() llama a crear() y recarga los datos al terminar', () => {
    usuarioServiceSpy.crear.and.returnValue(of({ id: 3, nombre: 'Marina', edad: 33 }));

    component.onCrear({ nombre: 'Marina', edad: 33 });

    expect(usuarioServiceSpy.crear).toHaveBeenCalledWith({ nombre: 'Marina', edad: 33 });
    // cargarDatos() vuelve a invocar listar()/obtenerEdadMaxima(): ya iban 1 vez por ngOnInit.
    expect(usuarioServiceSpy.listar).toHaveBeenCalledTimes(2);
  });

  it('onActualizar() llama a actualizar() con el id y los datos, y recarga', () => {
    usuarioServiceSpy.actualizar.and.returnValue(of({ id: 1, nombre: 'Ana', edad: 26 }));

    component.onActualizar({ id: 1, datos: { nombre: 'Ana', edad: 26 } });

    expect(usuarioServiceSpy.actualizar).toHaveBeenCalledWith(1, { nombre: 'Ana', edad: 26 });
    expect(usuarioServiceSpy.listar).toHaveBeenCalledTimes(2);
  });

  it('onEliminar() llama a eliminar() con el id y recarga', () => {
    usuarioServiceSpy.eliminar.and.returnValue(of(undefined));

    component.onEliminar(1);

    expect(usuarioServiceSpy.eliminar).toHaveBeenCalledWith(1);
    expect(usuarioServiceSpy.listar).toHaveBeenCalledTimes(2);
  });
});
