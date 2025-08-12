import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ListaClientesComponent } from './components/lista-clientes/lista-clientes.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, ListaClientesComponent],
  templateUrl: './app.html'
})
export class AppComponent {
  title = 'exemplo-angular';
}