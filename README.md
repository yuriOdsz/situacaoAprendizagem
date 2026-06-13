# Catálogo de Filmes e Atores

Aplicação web desenvolvida com Spring Boot para gerenciar usuários, filmes,
atores e os vínculos entre filmes e atores.

O sistema utiliza páginas renderizadas no servidor com Thymeleaf e Bootstrap.
As operações de exclusão são realizadas por JavaScript usando requisições
HTTP `DELETE`.

## Funcionalidades

- Cadastro e login de usuários;
- Listagem, cadastro, edição e exclusão de usuários;
- Listagem, cadastro, edição e exclusão de filmes;
- Listagem, cadastro, edição e exclusão de atores;
- Cadastro e gerenciamento dos vínculos entre filmes e atores;
- Criação e atualização automática das tabelas pelo Hibernate.

## Tecnologias

- Java 17;
- Spring Boot 3.2.0;
- Spring MVC;
- Spring Data JPA;
- Thymeleaf;
- MariaDB;
- Maven;
- Bootstrap 5;
- JavaScript.

## Pré-requisitos

Antes de executar o projeto, instale:

- Java Development Kit (JDK) 17;
- MariaDB;
- Maven, opcionalmente, pois o projeto inclui o Maven Wrapper.

## Configuração do banco de dados

Crie o banco utilizado pela aplicação:

```sql
CREATE DATABASE situacaoaprendizagem;
```

Por padrão, a conexão está configurada em
`src/main/resources/application.properties` da seguinte forma:

```properties
spring.datasource.url=jdbc:mariadb://localhost:3306/situacaoaprendizagem
spring.datasource.username=root
spring.datasource.password=
```

Altere o usuário e a senha conforme a configuração local do MariaDB. O
Hibernate está configurado com `spring.jpa.hibernate.ddl-auto=update`, portanto
as tabelas são criadas ou atualizadas automaticamente ao iniciar a aplicação.

## Como executar

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

Depois que a aplicação iniciar, acesse:

```text
http://localhost:8080/login
```

Na primeira utilização, selecione a opção de criar uma conta na tela de login.

## Principais rotas

| Método | Rota | Descrição |
|---|---|---|
| `GET`, `POST` | `/login` | Exibe e processa o login |
| `GET`, `POST` | `/registrausuario` | Registra um usuário |
| `GET` | `/home` | Exibe a página inicial |
| `GET`, `POST` | `/cadastrousuario` | Cadastra um usuário |
| `GET` | `/listausuarios` | Lista usuários |
| `GET`, `POST` | `/cadastrofilme` | Cadastra um filme |
| `GET` | `/listarfilme` | Lista filmes |
| `GET`, `POST` | `/cadastroator` | Cadastra um ator |
| `GET` | `/listaatores` | Lista atores |
| `GET`, `POST` | `/cadastrafilmeator` | Vincula um ator a um filme |
| `GET` | `/listarfilmeator` | Lista vínculos entre filmes e atores |

As telas de listagem disponibilizam ações para atualizar e excluir os
registros.

## Estrutura do projeto

```text
src/
|-- main/
|   |-- java/com/senai/situacaoAprendizagem/
|   |   |-- controllers/   # Rotas e integração com as páginas
|   |   |-- dtos/          # Objetos usados entre as camadas
|   |   |-- models/        # Entidades JPA
|   |   |-- repositories/  # Acesso ao banco com Spring Data JPA
|   |   `-- services/      # Regras de negócio
|   `-- resources/
|       |-- static/        # Scripts JavaScript
|       |-- templates/     # Páginas Thymeleaf
|       `-- application.properties
`-- test/                  # Testes automatizados
```

## Modelo de dados

- `USUARIO`: nome, e-mail e senha;
- `FILMES`: nome e classificação;
- `ATOR`: nome do ator;
- `FILME_ATOR`: vínculo entre um filme e um ator.

## Executar os testes

No Windows:

```powershell
.\mvnw.cmd test
```

No Linux ou macOS:

```bash
./mvnw test
```

## Observações de segurança e melhorias

Este é um projeto educacional. Antes de utilizá-lo em produção, recomenda-se:

- Implementar autenticação e controle de sessão com Spring Security;
- Armazenar senhas com hash seguro, como BCrypt;
- Validar os dados recebidos nos formulários;
- Tratar registros inexistentes e erros do banco de dados;
- Configurar credenciais por variáveis de ambiente;
- Ampliar a cobertura de testes automatizados.
