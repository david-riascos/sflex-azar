import { Component } from '@angular/core';
import { UsuariosPageComponent } from './features/usuarios/usuarios-page/usuarios-page.component';

@Component({
  selector: 'app-root',
  imports: [UsuariosPageComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.scss'
})
export class AppComponent {}
