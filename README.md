# ItauJava10x

API REST em Java e Spring Boot para registrar transacoes em memoria e calcular estatisticas das transacoes realizadas nos ultimos segundos configurados.

## Requisitos atendidos

- `POST /transacao` para receber transacoes.
- `DELETE /transacao` para limpar todas as transacoes em memoria.
- `GET /estatistica` para retornar `count`, `sum`, `avg`, `min` e `max`.
- Armazenamento somente em memoria, sem banco de dados e sem cache externo.
- Entrada e saida em JSON.
- Janela de estatisticas configuravel por `estatistica.segundos`, com valor padrao `60`.
- Documentacao OpenAPI via SpringDoc.
- Testes automatizados de integracao para os endpoints principais.

## Como executar

```bash
mvn spring-boot:run
```

A API ficara disponivel em:

```text
http://localhost:8080
```

## Como testar

```bash
mvn clean test
```

## Endpoints

### Criar transacao

```http
POST /transacao
Content-Type: application/json
```

```json
{
  "valor": 123.45,
  "dataHora": "2020-08-07T12:34:56.789-03:00"
}
```

Respostas:

- `201 Created` quando a transacao for aceita.
- `422 Unprocessable Entity` quando a transacao violar alguma regra de negocio.
- `400 Bad Request` quando o JSON for invalido ou nao puder ser interpretado.

Regras:

- `valor` e `dataHora` sao obrigatorios.
- `valor` deve ser maior ou igual a zero.
- `dataHora` nao pode estar no futuro.

### Limpar transacoes

```http
DELETE /transacao
```

Resposta:

- `200 OK`

### Consultar estatisticas

```http
GET /estatistica
```

Resposta:

```json
{
  "count": 10,
  "sum": 1234.56,
  "avg": 123.456,
  "min": 12.34,
  "max": 123.56
}
```

Quando nao houver transacoes no periodo configurado, todos os campos numericos retornam `0`.

## Configuracao

No arquivo `src/main/resources/application.yml`:

```yaml
estatistica:
  segundos: 60
```

## Documentacao da API

Com a aplicacao em execucao:

```text
http://localhost:8080/swagger-ui.html
```

## Docker

Build da imagem:

```bash
docker build -t itau-java10x .
```

Execucao:

```bash
docker run --rm -p 8080:8080 itau-java10x
```
