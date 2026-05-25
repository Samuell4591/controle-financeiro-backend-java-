💰 Controle Financeiro API
API REST para gerenciamento de finanças pessoais, permitindo controle de contas, categorias e transações financeiras.
🚀 Tecnologias
![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.4-brightgreen?style=flat-square)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-build-red?style=flat-square)
Java 17
Spring Boot 4.0.4
Spring Data JPA / Hibernate
MySQL
Maven
---
🏗️ Arquitetura
O projeto segue o padrão em camadas tradicional com Spring MVC:
```
src/
├── controller/     → Endpoints REST (Usuario, Conta, Categoria, Transação)
├── model/          → Entidades JPA (Usuario, Conta, Categoria, Transacao)
├── repository/     → Interfaces Spring Data JPA
└── service/        → Regras de negócio e orquestração
```
---
📋 Funcionalidades
✅ Cadastro e gerenciamento de usuários
✅ Controle de contas (corrente, poupança, etc.)
✅ Organização por categorias (alimentação, transporte, lazer...)
✅ Registro de transações de receita e despesa
✅ Persistência completa com MySQL
---
📡 Endpoints
Usuários
Método	URL	Descrição
`POST`	`/usuarios`	Criar usuário
`GET`	`/usuarios`	Listar usuários
`GET`	`/usuarios/{id}`	Buscar por ID
`PUT`	`/usuarios/{id}`	Atualizar usuário
`DELETE`	`/usuarios/{id}`	Remover usuário
Contas
Método	URL	Descrição
`POST`	`/contas`	Criar conta
`GET`	`/contas`	Listar contas
`GET`	`/contas/{id}`	Buscar por ID
Categorias
Método	URL	Descrição
`POST`	`/categorias`	Criar categoria
`GET`	`/categorias`	Listar categorias
Transações
Método	URL	Descrição
`POST`	`/transacoes`	Registrar transação
`GET`	`/transacoes`	Listar transações
`GET`	`/transacoes/{id}`	Buscar por ID
---
⚙️ Como rodar localmente
Pré-requisitos
Java 17+
MySQL 8.0+
Maven
Passo a passo
```bash
# 1. Clone o repositório
git clone https://github.com/Samuell4591/controle-financeiro-backend-java-.git
cd controle-financeiro-backend-java-

# 2. Crie o banco de dados
CREATE DATABASE controle_financeiro;

# 3. Configure o application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/controle_financeiro
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

# 4. Execute a aplicação
./mvnw spring-boot:run
```
A aplicação estará disponível em: `http://localhost:8080`
---
💡 Exemplo de uso
Criar um usuário:
```json
POST /usuarios
{
  "nome": "João Silva",
  "email": "joao@email.com"
}
```
Registrar uma transação:
```json
POST /transacoes
{
  "descricao": "Salário",
  "valor": 3000.00,
  "tipo": "RECEITA",
  "categoriaId": 1,
  "contaId": 1
}
```
---
👨‍💻 Autor
Samuel — Estudante de Ciências da Computação  
![GitHub](https://img.shields.io/badge/GitHub-Samuell4591-black?style=flat-square&logo=github)
