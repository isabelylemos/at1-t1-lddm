# Projeto LDDM - API de Gestão de Biblioteca (KMP + Ktor)

Aluna: Isabely Lemos de Araujo - DSM 5

Este projeto é um backend desenvolvido em **Kotlin Multiplatform (KMP)** para a gestão de uma biblioteca, incluindo o cadastro de autores e livros.

## Tecnologias Utilizadas
- **Kotlin Multiplatform (KMP)**: Estrutura compartilhada entre Server e Shared.
- **Ktor**: Framework para o servidor de API.
- **Exposed**: Framework ORM para persistência de dados.
- **PostgreSQL**: Banco de dados relacional.
- **Docker Compose**: Orquestração do banco de dados.
- **Swagger (OpenAPI)**: Documentação interativa das rotas.

## Como Executar o Projeto

### 1. Configuração do Banco de Dados (Docker)
Certifique-se de que o Docker Desktop está em execução. Na raiz do projeto, execute:
```bash
docker-compose up -d
````

### 2. Rodando a Aplicação
- No IntelliJ, selecione o SDK **JetBrains Runtime 21**.
- Localize o módulo `server` e execute a classe `Application.kt`.
- O servidor iniciará em: [http://localhost:8080](http://localhost:8080)

## Documentação da API (Swagger)
Acesse a interface para testar todos os endpoints (GET, POST, PUT, DELETE):
 [http://localhost:8080/swagger](http://localhost:8080/swagger)