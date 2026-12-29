# Order Management API

API REST para gerenciamento de pedidos, produtos, categorias e usuários desenvolvida em **Java 25** e **Spring Boot**, utilizando **Spring Data JPA / Hibernate** para persistência de dados, **H2** em memória para testes e driver **PostgreSQL** pronto para evolução em ambientes de desenvolvimento e produção.

## Tecnologias utilizadas

- **Java 25**
- **Spring Boot 4.2.0** (`spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`, `spring-boot-h2console`)
- **JPA / Hibernate**
- **H2 Database** (perfil `test`, com H2 Console)
- **PostgreSQL** (driver configurado no `pom.xml`)
- **Maven** (com Maven Wrapper: `mvnw` / `mvnw.cmd`)
- **Postman** (para testes dos endpoints REST)
- **Git e GitHub**
- **IntelliJ IDEA**

## Funcionalidades

- CRUD completo de **usuários** (consulta, listagem, criação, atualização e exclusão)
- Consulta e listagem de **pedidos**, **produtos** e **categorias**
- Mapeamento objeto-relacional (ORM) completo com **JPA / Hibernate**:
  - `User` `1:N` `Order`
  - `Order` `1:1` `Payment`
  - `Order` `1:N` `OrderItem` e `Product` `1:N` `OrderItem` (chave composta via `OrderItemPK`)
  - `Product` `N:N` `Category`
  - `OrderStatus` armazenado como enum (`WAITING_PAYMENT`, `PAID`, `SHIPPED`, `DELIVERED`, `CANCELED`)
- Carga inicial automática do banco de dados no perfil `test` (`TestConfig` com `CommandLineRunner`)
- Tratamento global de exceções com respostas padronizadas em JSON (`@ControllerAdvice`)

## Arquitetura e organização dos pacotes

O projeto segue a separação em camadas lógicas (**Resource → Service → Repository → Entities**):

```text
com.FatecMania.Order
├── OrderApplication
├── config
│   └── TestConfig
├── entities
│   ├── Category
│   ├── Order
│   ├── OrderItem
│   ├── Payment
│   ├── Product
│   ├── User
│   ├── enums
│   │   └── OrderStatus
│   └── pk
│       └── OrderItemPK
├── repositories
│   ├── CategoryRepository
│   ├── OrderItemRepository
│   ├── OrderRepository
│   ├── ProductRepository
│   └── UserRepository
├── resources
│   ├── CategoryResource
│   ├── OrderResource
│   ├── ProductResource
│   ├── UserResource
│   └── exceptions
│       ├── ResourceExceptionHandler
│       └── StandardError
└── services
    ├── CategoryService
    ├── OrderService
    ├── ProductService
    ├── UserService
    └── exceptions
        ├── DatabaseException
        └── ResourceNotFoundException

```

## Endpoints da API

Base URL local: `http://localhost:8080`

### Users (`/users`)

| Método | Rota | Descrição |
| --- | --- | --- |
| `GET` | `/users` | Lista todos os usuários |
| `GET` | `/users/{id}` | Busca um usuário por ID |
| `POST` | `/users` | Cadastra um novo usuário (retorna `201 Created` com header `Location`) |
| `PUT` | `/users/{id}` | Atualiza os dados de um usuário |
| `DELETE` | `/users/{id}` | Remove um usuário por ID (retorna `204 No Content`) |

### Orders (`/orders`)

| Método | Rota | Descrição |
| --- | --- | --- |
| `GET` | `/orders` | Lista todos os pedidos (com cliente, itens e pagamento) |
| `GET` | `/orders/{id}` | Busca um pedido por ID |

### Products (`/products`)

| Método | Rota | Descrição |
| --- | --- | --- |
| `GET` | `/products` | Lista todos os produtos (com suas categorias) |
| `GET` | `/products/{id}` | Busca um produto por ID |

### Categories (`/categories`)

| Método | Rota | Descrição |
| --- | --- | --- |
| `GET` | `/categories` | Lista todas as categorias |
| `GET` | `/categories/{id}` | Busca uma categoria por ID |

## Tratamento de exceções

Erros de negócio e integridade são capturados globalmente por `ResourceExceptionHandler` e retornados no formato `StandardError`:

* **`ResourceNotFoundException`** → HTTP `404 Not Found` (`"Resource not found"`)
* **`DatabaseException`** → HTTP `400 Bad Request` (`"Database error"`)

## Como executar

1. Clone o repositório:
```bash
git clone git@github.com:Bex30/Order-Management-API.git
cd Order-Management-API

```


2. Execute a aplicação usando o Maven Wrapper:
* **Linux / macOS:**
```bash
./mvnw spring-boot:run

```


* **Windows:**
```cmd
mvnw.cmd spring-boot:run

```




*(Ou execute diretamente a classe `OrderApplication` pela sua IDE.)*

A aplicação sobe por padrão com o perfil **`test`** (`spring.profiles.active=test`), que cria as tabelas automaticamente e executa o `TestConfig` populando **2 usuários**, **3 categorias**, **5 produtos**, **3 pedidos**, **4 itens de pedido** e **1 pagamento**.

## Testando a API

### Postman

Com o servidor rodando em `http://localhost:8080`, teste as rotas listadas acima.

Exemplo de body JSON para **`POST /users`**:

```json
{
  "name": "Bob Brown",
  "email": "bob@gmail.com",
  "phone": "977557755",
  "password": "123456"
}

```

Exemplo de body JSON para **`PUT /users/{id}`**:

```json
{
  "name": "Bob Green",
  "email": "bob@gmail.com",
  "phone": "977557755"
}

```

### H2 Console

Para inspecionar o banco em memória e as consultas SQL geradas pelo Hibernate:

1. Acesse: `http://localhost:8080/h2-console`
2. Preencha os dados de conexão:
* **JDBC URL:** `jdbc:h2:mem:testdb`
* **User Name:** `sa`
* **Password:** *(deixe em branco)*


3. Clique em **Connect**.


---

**Status:** Projeto desenvolvido para consolidação de conhecimentos em Java Back-end, Spring Boot, APIs REST e JPA/Hibernate.
