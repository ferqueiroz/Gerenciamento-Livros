# Exercício 01: Gerenciamento de Livros

## Enunciado
 Crie uma aplicação Spring Boot para gerenciar livros. O objetivo é praticar mapeamento JPA, criação de tabela customizada e uso do CRUD com operações RESTful.
 
## Entidade: Livro

| Atributo      | Tipo    | Descrição                                         |
| :---          | :---    | :---                                              |
| id            | Long    | Identificador único (chave primária, auto-gerado) |
| titulo        | String  | Título do livro                                   |
| autor         | String  | Autor do livro                                    |
| anoPublicacao | Integer | Ano de publicação                                 |

## Requisitos
  1. Crie uma entidade JPA chamada Livro com os atributos especificados
  2. Configure o nome da entidade JPA como Livro
  3. Configure o nome da tabela no banco como tb_livro
  4. Pelo menos dois atributos devem ter o nome do campo diferente do nome da coluna no banco, utilizando @Column(name="...")
  5. Implemente um repositório Spring Data JPA para a entidade
  6. Implemente um serviço para realizar as operações de CRUD
  7. Crie um controlador REST que exponha os seguintes endpoints

## Endpoints RESTful
* POST /livros — criar novo livro
* GET /livros — listar todos os livros
* GET /livros/{id} — buscar livro por ID
* DELETE /livros/{id} — deletar livro por ID
  
## Observações
* Não é necessário implementar validação de dados 
* Utilize as convenções Java para nomes de métodos, atributos e classes
* Seu código deve estar organizado em pacotes seguindo boas práticas (ex: entity, repository, service, controller)
