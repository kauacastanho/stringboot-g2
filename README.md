# Sistema de Gerenciamento de Contas Bancárias

## 📖 Sobre o Projeto

Este projeto foi desenvolvido utilizando **Java**, **Spring Boot**, **Spring Data JPA** e **MySQL**, com o objetivo de implementar uma API REST para gerenciamento de contas bancárias.

A aplicação permite realizar operações básicas de uma conta bancária, como:

- Criar contas
- Listar contas cadastradas
- Buscar uma conta por ID
- Realizar depósitos
- Realizar saques
- Ativar ou desativar contas

Além da API REST, o projeto possui uma interface web simples desenvolvida em **HTML, CSS e JavaScript**, permitindo a utilização das funcionalidades diretamente pelo navegador.

---

# 🛠 Tecnologias Utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- HTML
- CSS
- JavaScript
- Thunder Client (para testes da API)
- USBWebServer (ambiente MySQL local)

---

# ⚙️ Configuração do Banco de Dados

Exemplo de configuração do arquivo:

```properties
spring.datasource.url=jdbc:mysql://localhost:3307/banco_contas
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8081
```

> Ajuste a porta, nome do banco e credenciais conforme sua instalação.

---

# 🚀 Como Executar o Projeto

## 1. Iniciar o MySQL

Abra o USBWebServer e certifique-se de que o serviço MySQL está em execução.

---

## 2. Executar a aplicação Spring Boot

No terminal do projeto:

```bash
mvn spring-boot:run
```

ou

```bash
./mvnw spring-boot:run
```

---

# 🌐 Utilização via Interface Web

O projeto possui uma página HTML que permite:

- Criar contas
- Listar contas
- Depositar valores
- Sacar valores
- Ativar contas
- Desativar contas

Basta abrir o arquivo:

```text
pagina.html
```

no navegador.

A página realiza requisições para a API utilizando JavaScript e Fetch API.

<img width="616" height="436" alt="image" src="https://github.com/user-attachments/assets/e9b8e41c-6828-4b59-bfe4-f0430d681f1c" />

---

# 🔧 Utilização via Thunder Client

Também é possível utilizar todos os recursos da API através do Thunder Client, Postman ou Insomnia.

---

## Criar Conta

### POST

```http
http://localhost:8081/contas
```

### Body

```json
{
  "numeroConta": "12345",
  "nomeTitular": "Kaua",
  "saldo": 1000,
  "ativa": true
}
```

---

## Listar Todas as Contas

### GET

```http
http://localhost:8081/contas
```

---

## Buscar Conta por ID

### GET

```http
http://localhost:8081/contas/1
```

---

## Depositar

### PUT

```http
http://localhost:8081/contas/1/depositar
```

### Body

```json
{
  "valor": 500
}
```

---

## Sacar

### PUT

```http
http://localhost:8081/contas/1/sacar
```

### Body

```json
{
  "valor": 200
}
```

---

## Ativar Conta

### PUT

```http
http://localhost:8081/contas/1/status?ativa=true
```

---

## Desativar Conta

### PUT

```http
http://localhost:8081/contas/1/status?ativa=false
```

---

# 📋 Endpoints Disponíveis

| Método | Endpoint | Descrição |
|----------|----------|----------|
| POST | /contas | Criar conta |
| GET | /contas | Listar contas |
| GET | /contas/{id} | Buscar conta por ID |
| PUT | /contas/{id}/depositar | Depositar valor |
| PUT | /contas/{id}/sacar | Sacar valor |
| PUT | /contas/{id}/status | Ativar/Desativar conta |

---

# 📚 Conceitos Aplicados

Durante o desenvolvimento foram utilizados conceitos importantes de:

- Programação Orientada a Objetos (POO)
- API REST
- Spring Boot
- Spring Data JPA
- Persistência de Dados
- MySQL
- Arquitetura em Camadas
- CRUD
- JSON
- Requisições HTTP

---

# Kauã Castanho Theobald
