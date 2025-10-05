# Atividade de Backend

## Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.5.6**
- **Spring Data JPA**
- **MySQL**
- **MapStruct** - Mapeamento DTO/Entity
- **SpringDoc OpenAPI** - Documentação Swagger
- **Maven** - Gerenciamento de dependências

## Funcionalidades
- Criar eventos
- Listar todos os eventos
- Validação de dados
- Documentação automática com Swagger
- Mapeamento automático DTO/Entity

## Estrutura do Projeto

```
src/
├── main/
│   ├── java/
│   │   └── AtividadeBackend/
│   │       └── demo/
│   │           ├── DemoApplication.java
│   │           ├── controller/EventController.java
│   │           ├── service/EventService.java
│   │           ├── repository/EventRepository.java
│   │           ├── model/Event.java
│   │           ├── dto/EventDTO.java
│   │           └── mapper/EventMapper.java
│   └── resources/
│       └── application.properties
```

## Configuração e Execução

### Pré-requisitos
- Java 17+
- MySQL
- Maven

### Instalação

1. **Clone o repositório:**
```bash
git clone https://github.com/seu-usuario/event-management-api.git
```

2. **Configure o banco de dados:**
- Crie um banco MySQL chamado `database_atv`
- Configure as credenciais no `application.properties`

3. **Execute a aplicação:**
```bash
mvn spring-boot:run
```

## Endpoints da API

### Eventos
- `POST /api/events` - Criar um novo evento
- `GET /api/events` - Listar todos os eventos

### Documentação Interativa
- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **OpenAPI JSON:** http://localhost:8080/v3/api-docs

## Modelo de Dados

### Event
```java
{
  "id": Long,
  "title": String,
  "description": String,
  "eventDate": LocalDateTime
}
```

## Exemplo de Uso

### Criar Evento
```bash
curl -X POST http://localhost:8080/api/events \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Festa de Aniversário",
    "description": "Comemoração de 25 anos",
    "eventDate": "2024-12-25T20:00:00"
  }'
```

### Listar Eventos
```bash
curl http://localhost:8080/api/events
```

