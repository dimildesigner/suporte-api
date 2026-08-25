# API de Suporte Técnico

API REST para gerenciamento de solicitações de suporte técnico, desenvolvida com Spring Boot 3 e Java 21.

## Tecnologias

- Java 21
- Spring Boot 3.3.4
- Spring Web
- Spring Data JPA
- Spring Validation
- MySQL Connector
- H2 Database
- SpringDoc OpenAPI
- Maven

## Estrutura do projeto

```text
src/
├── main/
│   ├── java/
│   │   └── com/suporte/api/
│   │       ├── config/
│   │       ├── controller/
│   │       ├── dto/
│   │       ├── exception/
│   │       ├── model/
│   │       ├── repository/
│   │       ├── service/
│   │       └── ApiApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/
```

## Requisitos

- JDK 21+
- Maven 3.9+
- Git

## Executando a aplicação

Na raiz do projeto, execute:

```bash
./mvnw clean install
./mvnw spring-boot:run
```

No Windows, use:

```powershell
.\mvnw.cmd clean install
.\mvnw.cmd spring-boot:run
```

A aplicação estará disponível em:

- http://localhost:8080

## Banco de dados

A configuração padrão do projeto usa H2 em memória para desenvolvimento local, o que facilita execução sem necessidade de MySQL instalado.

### Configuração padrão

No arquivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:suporte-api;MODE=MySQL;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.username=sa
spring.datasource.password=
spring.datasource.driver-class-name=org.h2.Driver
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
```

### Console H2

Acesse:

- http://localhost:8080/h2-console

Use as credenciais:

- JDBC URL: `jdbc:h2:mem:suporte-api`
- Username: `sa`
- Password: vazio

## Documentação da API

A documentação Swagger fica disponível em:

- http://localhost:8080/swagger-ui/index.html

## Endpoints

### Solicitações

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/solicitacoes` | Cria uma nova solicitação |
| GET | `/api/solicitacoes` | Lista solicitações com filtros opcionais |
| GET | `/api/solicitacoes/{id}` | Busca uma solicitação por ID |
| PUT | `/api/solicitacoes/{id}` | Atualiza uma solicitação |
| PATCH | `/api/solicitacoes/{id}/status` | Altera o status |
| DELETE | `/api/solicitacoes/{id}` | Exclui uma solicitação |

### Filtros de listagem

- `tipo` : `INFORMATICA`, `ELETRICA`, `ZELADORIA`
- `status` : `PENDENTE`, `EM_ANDAMENTO`, `CONCLUIDO`

Exemplo:

```http
GET /api/solicitacoes?tipo=INFORMATICA&status=PENDENTE
```

## Modelagem de dados

A entidade principal é `Solicitacao`, com os seguintes campos:

- `id`
- `nif`
- `nomeSolicitante`
- `numeroSala`
- `codigoPatrimonio`
- `descricaoProblema`
- `tipoProblema`
- `status`

### Tipos de problema

- `INFORMATICA`
- `ELETRICA`
- `ZELADORIA`

### Status

- `PENDENTE`
- `EM_ANDAMENTO`
- `CONCLUIDO`

## Validações

A aplicação valida campos obrigatórios e regras de negócio, como:

- `nif` obrigatório
- `nomeSolicitante` obrigatório e com tamanho mínimo
- `numeroSala` obrigatório
- `codigoPatrimonio` obrigatório
- `descricaoProblema` obrigatório
- `tipoProblema` obrigatório
- transição de status inválida

## Regras de negócio

Algumas regras foram implementadas no serviço:

- solicitação concluída não pode ter status alterado
- solicitação em andamento não pode voltar para pendente

## Execução com MySQL real

Se quiser usar MySQL em vez do H2, altere o `application.properties` para algo semelhante a:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/suporte_api?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=sua_senha
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update
```

Lembre-se de adicionar o driver MySQL no projeto, que já está configurado no `pom.xml`.

## Observações

- O projeto segue boas práticas de REST com DTOs, service layer e repository layer.
- O tratamento de exceções está centralizado em `GlobalExceptionHandler`.
- A documentação Swagger facilita testes manuais dos endpoints.

## Autor

Projeto desenvolvido para fins de demonstração de uma API de suporte técnico.
