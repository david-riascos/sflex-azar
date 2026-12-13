import { ComponentFixture, TestBed } from '@angular/core/testing';
import { NoopAnimationsModule } from '@angular/platform-browser/animations';

import { ListaUsuariosComponent } from './lista-usuarios.component';
import { Usuario } from '../../../core/models/usuario.model';

describe('ListaUsuariosComponent', () => {
  let component: ListaUsuariosComponent;
  let fixture: ComponentFixture<ListaUsuariosComponent>;

  const usuarios: Usuario[] = [
    { id: 1, nombre: 'Ana', edad: 25 },
    { id: 2, nombre: 'Andrea', edad: 28 },
    { id: 3, nombre: 'Carlos', edad: 30 }
  ];

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ListaUsuariosComponent, NoopAnimationsModule]
    }).compileComponents();

    fixture = TestBed.createComponent(ListaUsuariosComponent);
    component = fixture.componentInstance;
    component.usuarios = usuarios;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('sin filtro, usuariosFiltrados devuelve el listado completo', () => {
    expect(component.usuariosFiltrados).toEqual(usuarios);
  });

  it('el filtro es insensible a mayúsculas/minúsculas', () => {
    component.filtro = 'AN';
    expect(component.usuariosFiltrados.map(u => u.nombre)).toEqual(['Ana', 'Andrea']);

    component.filtro = 'an';
    expect(component.usuariosFiltrados.map(u => u.nombre)).toEqual(['Ana', 'Andrea']);
  });

  it('el filtro ignora espacios al inicio/final', () => {
    component.filtro = '  carlos  ';
    expect(component.usuariosFiltrados.map(u => u.nombre)).toEqual(['Carlos']);
  });

  it('un filtro sin coincidencias devuelve una lista vacía', () => {
    component.filtro = 'xyz';
    expect(component.usuariosFiltrados).toEqual([]);
  });

  it('seleccionar() marca el nombre como activo y emite el nombre por el Output', () => {
    let nombreEmitido: string | undefined;
    component.nombreSeleccionado.subscribe(nombre => (nombreEmitido = nombre));

    component.seleccionar('Ana');

    expect(component.nombreActivo).toBe('Ana');
    expect(nombreEmitido).toBe('Ana');
  });

  it('el template muestra únicamente los nombres, no las edades', () => {
    const texto = fixture.nativeElement.textContent as string;
    expect(texto).toContain('Ana');
    expect(texto).not.toContain('25');
  });
});
