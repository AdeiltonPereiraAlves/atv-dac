# atv-dac
# 📚 Sistema de Cadastro de Livros

Sistema simples de cadastro e gerenciamento de livros para uma biblioteca, desenvolvido em **Java 17** com **Spring Boot 3.5**, utilizando arquitetura em camadas, JPA e banco H2 em memória.  

O projeto implementa um **CRUD completo** com validações, transações e testes unitários (JUnit 5 + Mockito).

---

## 🏗 Arquitetura do Projeto

O projeto foi estruturado em 4 camadas:

src/main/java
└── org.example.library
├── interface → Controllers (API REST)
├── application → Serviços e regras de controle
├── domain → Entidades, repositórios e regras de negócio
└── infrastructure → Implementação JPA, mapeamento e configurações



---

## 🔧 Tecnologias Utilizadas

- **Java 17** – Linguagem principal
- **Spring Boot 3.5** – Framework principal
- **Spring Data JPA** – Persistência de dados
- **H2 Database** – Banco em memória
- **JUnit 5 + Mockito** – Testes unitários
- **Maven** – Gerenciador de dependências

---

## 📌 Requisitos Funcionais

- **Cadastrar Livro**  
  - ISBN deve ser único
  - Campos obrigatórios: título, autor, ISBN, ano de publicação, quantidade em estoque  

- **Listar Livros**  
  - Listagem completa
  - Busca por ID
  - Busca por ISBN  

- **Atualizar Livro**  
  - Não permite alterar ISBN para um já existente  

- **Remover Livro**  
  - Valida se o livro existe antes de remover

---

## 🔗 Endpoints da API

### Cadastrar Livro
**POST /livros**

```json
{
  "titulo": "Clean Code",
  "autor": "Robert C. Martin",
  "isbn": "9780132350884",
  "anoPublicacao": 2008,
  "quantidadeEstoque": 12
}
Listar Todos os Livros
GET /livros

Buscar Livro por ID
GET /livros/{id}

Buscar Livro por ISBN
GET /livros/isbn/{isbn}

Atualizar Livro
PUT /livros/{id}

json

{
  "titulo": "Clean Code — Edição Revisada",
  "autor": "Robert C. Martin",
  "isbn": "9780132350884",
  "anoPublicacao": 2020,
  "quantidadeEstoque": 20
}
Remover Livro
DELETE /livros/{id}

🧪 Testes Unitários
O projeto contém testes unitários cobrindo:

Cadastro de livros

Listagem de livros

Busca por ID e ISBN

Atualização de livros

Remoção de livros

Utilizando JUnit 5 + Mockito, garantindo validações de regras de negócio e comportamento esperado.

🗄 Banco de Dados H2
Console acessível em:


http://localhost:8080/h2-console
JDBC URL:



jdbc:h2:mem:testdb
▶️ Como Executar
No terminal, dentro do diretório do projeto:


mvn spring-boot:run
Ou execute pelo IntelliJ:
Run → Run Application
