# Product CRUD

API REST para cadastro de produtos, feita com **Java 21**, **Spring Boot 4.2.1**, **Spring Data JPA** e **MySQL**.

O sistema expõe as operações de CRUD (Create, Read, Update, Delete) em `/products`. A aplicação segue uma arquitetura em camadas: o controller recebe HTTP, cada caso de uso vive em um service próprio, o repositório persiste no banco e os DTOs separam o contrato da API da entidade JPA.

Repositório: [github.com/joaoAlves77/productcrud](https://github.com/joaoAlves77/productcrud)

Para o roteiro de apresentação na entrevista técnica, veja [docs/APRESENTACAO-ENTREVISTA.md](docs/APRESENTACAO-ENTREVISTA.md).

---

## Stack

| Tecnologia | Versão / detalhe | Papel no projeto |
|---|---|---|
| Java | 21 | Linguagem |
| Spring Boot | 4.2.1 | Framework e servidor embutido (Tomcat) |
| Spring Web MVC | starter `spring-boot-starter-webmvc` | Controllers REST e JSON |
| Spring Data JPA | starter `spring-boot-starter-data-jpa` | Persistência com Hibernate |
| MySQL | banco `crud_db` na porta `3307` | Banco relacional |
| Lombok | via annotation processor | Getters, setters, construtor e logs |
| Maven Wrapper | Maven 3.10.2 | Build sem instalar Maven global |

No Spring Boot 4 o starter web se chama `spring-boot-starter-webmvc` (antes era `spring-boot-starter-web`).

---

## Arquitetura

```
Cliente HTTP (Postman, curl, front-end)
        |
        v
ProductRestController          camada de API
        |
        v
*ProductService                um service por caso de uso
        |
        v
ProductRepository              Spring Data JPA
        |
        v
MySQL (tabela product)
```

Pacotes em `src/main/java/com/joao/productcrud/`:

| Pacote | Responsabilidade |
|---|---|
| `restcontrollers` | Endpoints HTTP e delegação para os services |
| `services` | Regras de cada operação (criar, listar, buscar, atualizar, excluir) |
| `repositories` | Acesso ao banco via `JpaRepository` |
| `entities` | Modelo persistido (`Product`) |
| `dtos` | Entrada (`ProductRequest`) e saída (`ProductResponse`) da API |

Fluxo de uma requisição:

1. O Tomcat recebe o HTTP e o Spring MVC encaminha para o método do controller.
2. O JSON vira `ProductRequest` (Jackson).
3. O service converte o DTO em entidade, chama o repositório e monta a resposta.
4. O repositório gera o SQL (Hibernate) e o MySQL executa.
5. A API devolve JSON ou só o status HTTP.

---

## Estrutura do projeto

```
productcrud/
├── pom.xml
├── mvnw / mvnw.cmd
├── README.md
├── docs/
│   └── APRESENTACAO-ENTREVISTA.md
└── src/
    ├── main/
    │   ├── java/com/joao/productcrud/
    │   │   ├── ProductcrudApplication.java
    │   │   ├── restcontrollers/ProductRestController.java
    │   │   ├── services/
    │   │   │   ├── CreateProductService.java
    │   │   │   ├── ListAllProductService.java
    │   │   │   ├── GetByIdProductService.java
    │   │   │   ├── UpdateByIdProductService.java
    │   │   │   └── DeleteByIdProductService.java
    │   │   ├── repositories/ProductRepository.java
    │   │   ├── entities/Product.java
    │   │   └── dtos/
    │   │       ├── ProductRequest.java
    │   │       └── ProductResponse.java
    │   └── resources/application.properties
    └── test/java/com/joao/productcrud/ProductcrudApplicationTests.java
```

---

## Modelo de dados

Entidade `Product` mapeada para a tabela `product`:

| Coluna | Tipo no MySQL | Campo Java | Observação |
|---|---|---|---|
| `id` | `BIGINT` AUTO_INCREMENT | `Long` | Chave primária, gerada pelo banco |
| `name` | `VARCHAR(255)` | `String` | Nome do produto |
| `price` | `DECIMAL(38,2)` | `BigDecimal` | Preço (adequado para dinheiro) |
| `quantity` | `INT` | `Integer` | Quantidade em estoque |

`ProductRequest` envia `name`, `price` e `quantity`.  
`ProductResponse` devolve `id`, `name`, `price` e `quantity`.

---

## Endpoints

Base URL local: `http://localhost:8080`

| Método | Caminho | Descrição | Sucesso | Não encontrado |
|---|---|---|---|---|
| `POST` | `/products` | Cria um produto | `200` + id (`Long`) | — |
| `GET` | `/products` | Lista todos | `200` + lista | — |
| `GET` | `/products/{id}` | Busca por id | `200` + produto | `404` |
| `PUT` | `/products/{id}` | Atualiza por id | `200` sem corpo | `404` |
| `DELETE` | `/products/{id}` | Remove por id | `200` sem corpo | `404` |

### Criar produto

```http
POST /products
Content-Type: application/json

{
  "name": "Teclado mecânico",
  "price": 349.90,
  "quantity": 12
}
```

Resposta: `200 OK` com o id gerado, por exemplo `1`.

### Listar produtos

```http
GET /products
```

```json
[
  {
    "id": 1,
    "name": "Teclado mecânico",
    "price": 349.90,
    "quantity": 12
  }
]
```

### Buscar por id

```http
GET /products/1
```

### Atualizar

```http
PUT /products/1
Content-Type: application/json

{
  "name": "Teclado mecânico RGB",
  "price": 399.90,
  "quantity": 8
}
```

### Excluir

```http
DELETE /products/1
```

### Exemplos com curl

```bash
# criar
curl -X POST http://localhost:8080/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Teclado mecânico","price":349.90,"quantity":12}'

# listar
curl http://localhost:8080/products

# buscar
curl http://localhost:8080/products/1

# atualizar
curl -X PUT http://localhost:8080/products/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Teclado mecânico RGB","price":399.90,"quantity":8}'

# excluir
curl -X DELETE http://localhost:8080/products/1
```

---

## Como executar

### Pré-requisitos

- JDK 21
- MySQL acessível em `127.0.0.1:3307`
- Banco `crud_db` criado

Crie o banco:

```sql
CREATE DATABASE crud_db;
```

Ajuste usuário e senha em `src/main/resources/application.properties` se o seu MySQL for diferente. A configuração atual aponta para:

- URL: `jdbc:mysql://127.0.0.1:3307/crud_db`
- usuário: `root`
- senha: definida no mesmo arquivo

Com `spring.jpa.hibernate.ddl-auto=update`, o Hibernate cria ou atualiza a tabela `product` na subida da aplicação.

### Subir a API

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

A API fica em `http://localhost:8080`.

### Compilar e testar

```bash
./mvnw clean test
./mvnw clean package
```

O teste atual (`ProductcrudApplicationTests`) sobe o contexto Spring. Ele precisa do MySQL no ar, porque a aplicação usa datasource real.

---

## Configuração

Arquivo `src/main/resources/application.properties`:

| Propriedade | Valor atual | Efeito |
|---|---|---|
| `spring.application.name` | `productcrud` | Nome da aplicação |
| `spring.datasource.url` | `jdbc:mysql://127.0.0.1:3307/crud_db` | Conexão JDBC |
| `spring.datasource.username` | `root` | Usuário do banco |
| `spring.datasource.password` | definida no arquivo | Senha do banco |
| `spring.jpa.show-sql` | `true` | Imprime o SQL no console |
| `spring.jpa.hibernate.ddl-auto` | `update` | Atualiza o schema automaticamente |

Em um ambiente real, usuário e senha devem vir de variáveis de ambiente, e `ddl-auto` deve ficar em `validate` ou ser substituído por migrations (Flyway/Liquibase).

---

## Decisões de implementação

- **Um service por caso de uso.** Cada operação tem sua própria classe (`CreateProductService`, `ListAllProductService`, etc.). Isso deixa o controller fino e cada regra isolada.
- **DTOs na borda da API.** A entidade JPA não é exposta diretamente no JSON de entrada. `ProductRequest` entra, `ProductResponse` sai.
- **Injeção por construtor.** `@RequiredArgsConstructor` do Lombok gera o construtor com os campos `final`. O Spring injeta as dependências sem `@Autowired` nos campos.
- **`BigDecimal` para preço.** Evita erro de ponto flutuante em valores monetários.
- **`GenerationType.IDENTITY`.** O MySQL gera o `id` com `AUTO_INCREMENT`.
- **404 quando o id não existe.** Busca, atualização e exclusão consultam o repositório antes de responder.

---

## Limitações atuais

Estas limitações são conhecidas e fazem parte do estágio atual do projeto:

- Create devolve `200` em vez de `201 Created`.
- Update e delete devolvem `200` em vez de `204 No Content`.
- Não há Bean Validation (`@Valid`, `@NotBlank`, `@Positive`).
- Não há tratamento global de exceções (`@ControllerAdvice`).
- Os services devolvem `ResponseEntity`, misturando HTTP com regra de negócio.
- Não há paginação, filtros nem ordenação na listagem.
- Não há testes de controller, service ou repositório além do `contextLoads`.
- Credenciais do banco estão no `application.properties`.
- Não há autenticação.

---

## Próximos passos sugeridos

1. Validar o payload com Bean Validation.
2. Tratar erros com `@RestControllerAdvice` e um corpo de erro padrão.
3. Ajustar os status HTTP (`201`, `204`).
4. Tirar `ResponseEntity` dos services e deixar o HTTP só no controller.
5. Adicionar testes com `@WebMvcTest` e banco em memória ou Testcontainers.
6. Externalizar credenciais.
7. Paginar `GET /products`.
8. Documentar a API com OpenAPI/Swagger.
