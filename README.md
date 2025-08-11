# Board - Board de tarefas (Spring Boot)

Projeto exemplo de um board de tarefas.

## Requisitos
- Java 17+
- Maven

## Como rodar localmente
1. Build:
```bash
mvn clean package
```
2. Rodar:
```bash
java -jar target/board-0.0.1-SNAPSHOT.jar
```
3. Endpoints:
- `GET /api/tasks` - listar tarefas
- `POST /api/tasks` - criar (body JSON conforme TaskRequest)
- `GET /api/tasks/{id}`
- `PUT /api/tasks/{id}`
- `DELETE /api/tasks/{id}`

4. H2 Console: `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:mem:boarddb`  

