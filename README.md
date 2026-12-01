# Sistema de Troca de Mensagens

Projeto desenvolvido para a disciplina de **Linguagem de Programação** do **IFSul** (Instituto Federal Sul-rio-grandense). A aplicação consiste em um sistema web de troca de mensagens no estilo e-mail, permitindo o cadastro, autenticação e envio/recebimento de mensagens entre usuários.

## Funcionalidades

- Cadastro e autenticação de usuários com token **JWT**
- Envio de mensagens para outros usuários
- Visualização de caixa de entrada (mensagens recebidas) e mensagens enviadas
- Listagem de todas as mensagens e filtro por usuário
- Pesquisa de mensagens por conteúdo e busca de usuários

## Tecnologias Utilizadas

### Back-end
- **Java 8**
- **Spring Boot 2.1.5** (Spring Web, Spring Data JPA, Spring Security)
- **JWT (`jjwt`)** para autenticação
- **PostgreSQL** como banco de dados
- **Maven** e **Lombok**

### Front-end
- **React 16**
- **React Router DOM v4**
- **Axios** para consumo da API
- **Bootstrap 4** / **Reactstrap**
- **Vite**

## Como Executar o Projeto

### Pré-requisitos
- **Java JDK 8+** e **Maven**
- **PostgreSQL** rodando localmente
- **Node.js**

### 1. Banco de Dados
Crie um banco de dados no PostgreSQL chamado `trabalholp`:
```sql
CREATE DATABASE trabalholp;
