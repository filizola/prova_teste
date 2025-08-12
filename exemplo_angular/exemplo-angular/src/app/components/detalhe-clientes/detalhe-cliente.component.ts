import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Cliente } from '../../services/cliente.service';

@Component({
  selector: 'app-detalhe-cliente',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './detalhe-cliente.component.html'
})
export class DetalheClienteComponent {
  @Input() cliente?: Cliente;
}
