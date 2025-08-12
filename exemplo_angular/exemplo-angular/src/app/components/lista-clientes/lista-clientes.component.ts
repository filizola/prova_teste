import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Cliente, ClienteService } from '../../services/cliente.service';
import { DetalheClienteComponent } from '../detalhe-clientes/detalhe-cliente.component';

@Component({
  selector: 'app-lista-clientes',
  standalone: true,
  imports: [CommonModule, DetalheClienteComponent],
  templateUrl: './lista-clientes.component.html'
})
export class ListaClientesComponent implements OnInit {
  clientes: Cliente[] = [];
  clienteSelecionado?: Cliente;

  constructor(private clienteService: ClienteService) {}

  ngOnInit(): void {
    this.carregarClientes();
  }

  carregarClientes(): void {
    this.clienteService.listarClientes().subscribe({
      next: (dados) => {
        this.clientes = dados;
      },
      error: (erro) => {
        console.log('Erro ao carregar clientes:', erro);
        // Dados de fallback
        this.clientes = [
          { id: 1, nome: 'Cliente Exemplo', email: 'exemplo@email.com' }
        ];
      }
    });
  }

  selecionarCliente(cliente: Cliente) {
    this.clienteSelecionado = cliente;
  }
}
