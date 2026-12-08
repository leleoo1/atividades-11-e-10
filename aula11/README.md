# Aula 11 – Aplicação Executável, Docker e Actuator

Requisitos: Java 21, Maven, Docker.

Antes de tudo: `mvn test` (testes herdados da Aula 10).

### 1. Build e JAR
```
mvn clean package
java -jar target/app.jar
```
(sem banco rodando a aplicação não sobe; use o passo 4, ou suba um Postgres local)

### 2. Variáveis de ambiente (Linux/macOS)
```
export DB_URL=jdbc:postgresql://localhost:5432/backend
export DB_USER=postgres
export DB_PASSWORD=postgres
export SPRING_PROFILES_ACTIVE=prod
java -jar target/app.jar
```
No PowerShell: `$env:DB_URL="..."`

### 3. Docker
```
docker build -t backend-aula .
docker run -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e DB_URL=jdbc:postgresql://host.docker.internal:5432/backend \
  -e DB_USER=postgres -e DB_PASSWORD=postgres \
  backend-aula
```
(`localhost` dentro do container aponta para o próprio container.)

### 4. Compose (API + PostgreSQL)
```
mvn clean package
docker compose up --build
docker compose down        # encerra (o volume postgres_data mantém os dados)
```

### 5. Actuator
```
curl http://localhost:8080/actuator/health
# {"status":"UP"}
```

### 6. Testando a API
```
curl -X POST localhost:8080/clientes -H "Content-Type: application/json" -d '{"nome":"Maria"}'
curl -X POST localhost:8080/pedidos  -H "Content-Type: application/json" -d '{"clienteId":1,"valorTotal":200}'
```
