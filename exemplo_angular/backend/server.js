const express = require('express');
const cors = require('cors');

const app = express();
const PORT = 8080;

// Middleware
app.use(cors());
app.use(express.json());

// Dados mockados
const clientes = [
  { id: 1, nome: 'João Silva', email: 'joao.silva@email.com' },
  { id: 2, nome: 'Maria Santos', email: 'maria.santos@email.com' },
  { id: 3, nome: 'Pedro Oliveira', email: 'pedro.oliveira@email.com' },
  { id: 4, nome: 'Ana Costa', email: 'ana.costa@email.com' },
  { id: 5, nome: 'Carlos Ferreira', email: 'carlos.ferreira@email.com' }
];

// Rotas da API
app.get('/api/clientes', (req, res) => {
  console.log('GET /api/clientes - Retornando lista de clientes');
  res.json(clientes);
});

app.get('/api/clientes/:id', (req, res) => {
  const id = parseInt(req.params.id);
  const cliente = clientes.find(c => c.id === id);
  
  if (cliente) {
    console.log(`GET /api/clientes/${id} - Cliente encontrado`);
    res.json(cliente);
  } else {
    console.log(`GET /api/clientes/${id} - Cliente não encontrado`);
    res.status(404).json({ erro: 'Cliente não encontrado' });
  }
});

app.post('/api/clientes', (req, res) => {
  const novoCliente = {
    id: clientes.length + 1,
    nome: req.body.nome,
    email: req.body.email
  };
  
  clientes.push(novoCliente);
  console.log('POST /api/clientes - Novo cliente criado:', novoCliente);
  res.status(201).json(novoCliente);
});

// Iniciar servidor
app.listen(PORT, () => {
  console.log(`🚀 Servidor rodando em http://localhost:${PORT}`);
  console.log(`📋 API disponível em http://localhost:${PORT}/api/clientes`);
});