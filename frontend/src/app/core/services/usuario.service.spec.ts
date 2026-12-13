import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';
import { UsuarioService } from './usuario.service';
import { Usuario, UsuarioRequest } from '../models/usuario.model';

describe('UsuarioService', () => {
  let service: UsuarioService;
  let httpMock: HttpTestingController;
  const apiUrl = 'http://localhost:8080/usuarios';

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule]
    });
    service = TestBed.inject(UsuarioService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    // Garantiza que no quede ninguna petición HTTP sin verificar entre pruebas.
    httpMock.verify();
  });

  it('listar() hace un GET a /usuarios y devuelve el listado', () => {
    const usuariosEsperados: Usuario[] = [
      { id: 1, nombre: 'Ana', edad: 25 },
      { id: 2, nombre: 'Carlos', edad: 30 }
    ];

    service.listar().subscribe(usuarios => {
      expect(usuarios).toEqual(usuariosEsperados);
    });

    const peticion = httpMock.expectOne(apiUrl);
    expect(peticion.request.method).toBe('GET');
    peticion.flush(usuariosEsperados);
  });

  it('obtenerEdadMaxima() hace un GET a /usuarios/edad-maxima y devuelve el número', () => {
    service.obtenerEdadMaxima().subscribe(edad => {
      expect(edad).toBe(30);
    });

    const peticion = httpMock.expectOne(`${apiUrl}/edad-maxima`);
    expect(peticion.request.method).toBe('GET');
    peticion.flush(30);
  });

  it('crear() hace un POST a /usuarios con el body recibido', () => {
    const request: UsuarioRequest = { nombre: 'David', edad: 20 };
    const creado: Usuario = { id: 10, nombre: 'David', edad: 20 };

    service.crear(request).subscribe(usuario => {
      expect(usuario).toEqual(creado);
    });

    const peticion = httpMock.expectOne(apiUrl);
    expect(peticion.request.method).toBe('POST');
    expect(peticion.request.body).toEqual(request);
    peticion.flush(creado);
  });

  it('actualizar() hace un PUT a /usuarios/{id} con el body recibido', () => {
    const request: UsuarioRequest = { nombre: 'David', edad: 21 };
    const actualizado: Usuario = { id: 10, nombre: 'David', edad: 21 };

    service.actualizar(10, request).subscribe(usuario => {
      expect(usuario).toEqual(actualizado);
    });

    const peticion = httpMock.expectOne(`${apiUrl}/10`);
    expect(peticion.request.method).toBe('PUT');
    expect(peticion.request.body).toEqual(request);
    peticion.flush(actualizado);
  });

  it('eliminar() hace un DELETE a /usuarios/{id}', () => {
    service.eliminar(10).subscribe(respuesta => {
      expect(respuesta).toBeNull();
    });

    const peticion = httpMock.expectOne(`${apiUrl}/10`);
    expect(peticion.request.method).toBe('DELETE');
    peticion.flush(null);
  });
});
