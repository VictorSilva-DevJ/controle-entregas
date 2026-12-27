# API de Controle de Entregas e Ganhos

API REST desenvolvida em Java com Spring Boot e MySQL para registrar entregas (foco em 99 Food), controlar despesas da rotina na rua e calcular automaticamente o lucro líquido e o ganho por quilômetro rodado em qualquer período.

## Por que criei este projeto

Trabalho fazendo entregas de moto pela 99 Food e percebi que olhar apenas o valor bruto do aplicativo não mostra o quanto realmente sobra no bolso depois de descontar combustível, manutenção e alimentação. Decidi construir esta API para resolver esse problema real no meu dia a dia e, ao mesmo tempo, praticar na prática os fundamentos de desenvolvimento Back-end que o mercado exige: modelagem relacional, arquitetura em camadas, validação de dados, tratamento global de erros e documentação com Swagger.

## Funcionalidades

- Cadastro, listagem, consulta por ID, atualização e remoção (CRUD) de **entregas**
- Cadastro, listagem, consulta por ID, atualização e remoção (CRUD) de **despesas** por categoria (`COMBUSTIVEL`, `MANUTENCAO`, `ALIMENTACAO` e `OUTROS`)
- Cálculo automático do **resumo financeiro** por período (`inicio` e `fim`):
  - Total de corridas realizadas
  - Faturamento bruto e total de despesas
  - Lucro líquido real
  - Quilometragem total rodada
  - Ganho bruto por km e lucro líquido por km
- Precisão financeira usando `BigDecimal` (no Java) e `DECIMAL(10, 2)` (no MySQL)
- Validação de campos obrigatórios e valores positivos com Bean Validation
- Tratamento global de exceções (`@RestControllerAdvice`) retornando erros padronizados em português
- Documentação interativa com **Swagger UI (OpenAPI 3)**

## Tecnologias utilizadas

- **Java 25+** (LTS; configurado no `pom.xml`)
- **Spring Boot 4.2.1** (Spring Web MVC, Spring Data JPA e Validation)
- **Hibernate ORM 7.4**
- **MySQL 8.0**
- **Springdoc OpenAPI (Swagger UI)** — linha `3.x`
- **Maven**

## Estrutura do projeto

O código segue a separação em camadas dentro de `src/main/java/br/com/victor/controle_entregas`:

```text
controle_entregas/
├── config/
│   └── OpenApiConfig.java             # Configuração de título e descrição do Swagger
├── controller/
│   ├── EntregaController.java         # Rotas REST de /entregas
│   ├── DespesaController.java         # Rotas REST de /despesas
│   └── ResumoController.java          # Rota REST de /resumo
├── dto/
│   └── ResumoFinanceiro.java          # Record com os totais e indicadores por km
├── exception/
│   ├── ErroResposta.java              # Formato padrão das respostas de erro
│   ├── GlobalExceptionHandler.java    # Tratamento centralizado (@RestControllerAdvice)
│   └── RecursoNaoEncontradoException.java
├── model/
│   ├── Entrega.java                   # Entidade mapeada para a tabela entregas
│   ├── Despesa.java                   # Entidade mapeada para a tabela despesas
│   └── TipoDespesa.java               # Enum das categorias de despesa
├── repository/
│   ├── EntregaRepository.java         # Persistência e filtro por período (JPA)
│   └── DespesaRepository.java         # Persistência e filtro por período (JPA)
├── service/
│   └── ResumoService.java             # Regras de cálculo financeiro e médias por km
└── ControleEntregasApplication.java   # Classe principal
```

## Endpoints da API

### Documentação Swagger
![Swagger UI](docs/swagger.png)

### Retorno do endpoint `/resumo`
![Resumo Financeiro](docs/resumo.png)

### Entregas (`/entregas`)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/entregas` | Lista todas as entregas |
| `GET` | `/entregas/{id}` | Busca uma entrega pelo ID |
| `POST` | `/entregas` | Cadastra uma nova entrega (plataforma padrão: `99 Food`) |
| `PUT` | `/entregas/{id}` | Atualiza os dados de uma entrega |
| `DELETE` | `/entregas/{id}` | Remove uma entrega pelo ID |

### Despesas (`/despesas`)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/despesas` | Lista todas as despesas |
| `GET` | `/despesas/{id}` | Busca uma despesa pelo ID |
| `POST` | `/despesas` | Cadastra uma nova despesa |
| `PUT` | `/despesas/{id}` | Atualiza os dados de uma despesa |
| `DELETE` | `/despesas/{id}` | Remove uma despesa pelo ID |

### Resumo Financeiro (`/resumo`)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/resumo?inicio=YYYY-MM-DD&fim=YYYY-MM-DD` | Retorna faturamento, despesas, lucro líquido, km rodados e ganhos por km no período |

## Exemplos de uso

### Cadastrar entrega (`POST /entregas`)

```json
{
  "dataHora": "2026-12-07T20:36:00",
  "plataforma": "99 Food",
  "valorGanho": 16.10,
  "distanciaKm": 7.70,
  "observacao": "Entrega rapida"
}
```

### Cadastrar despesa (`POST /despesas`)

```json
{
  "dataDespesa": "2026-12-07",
  "tipo": "COMBUSTIVEL",
  "valor": 15.00,
  "descricao": "Abastecimento gasolina comum"
}
```

### Resposta do resumo (`GET /resumo?inicio=2026-12-01&fim=2026-12-31`)

```json
{
  "inicio": "2026-12-01",
  "fim": "2026-12-31",
  "totalCorridas": 4,
  "faturamentoBruto": 55.13,
  "totalDespesas": 15,
  "lucroLiquido": 40.13,
  "totalKm": 31.1,
  "ganhoBrutoPorKm": 1.77,
  "lucroLiquidoPorKm": 1.29
}
```

### Resposta padronizada de erro (`404 Not Found`)

Quando uma entrega ou despesa não é encontrada (ou quando há erro de validação `400 Bad Request`), a API devolve um JSON padronizado em português com `timestamp`, `status`, `erro`, `mensagem` e `campos`.

## Como executar localmente

### Pré-requisitos

- **Java JDK 25** ou superior
- **MySQL 8** instalado e rodando localmente

### 1. Configurar a conexão com o banco

No arquivo `src/main/resources/application.properties`, ajuste a senha do seu usuário local do MySQL (ou defina a variável de ambiente `DB_PASSWORD`):

```properties
spring.application.name=controle-entregas

spring.datasource.url=jdbc:mysql://localhost:3306/controle_entregas?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD:sua_senha_aqui}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

O banco `controle_entregas` e as tabelas `entregas` e `despesas` são criados automaticamente ao iniciar a aplicação.

### 2. Iniciar a aplicação

Na pasta raiz do projeto, execute:

**Windows (PowerShell):**
```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**
```bash
./mvnw spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

### 3. Testar pelo Swagger UI

Com a aplicação rodando, acesse no navegador:

```text
http://localhost:8080/swagger-ui.html
```

Ao testar rotas `POST` pelo Swagger, remova o campo `"id"` gerado no exemplo para que o MySQL crie o identificador automaticamente.

## Próximas melhorias planejadas

- Resumo de despesas agrupado por categoria (`COMBUSTIVEL`, `MANUTENCAO`, `ALIMENTACAO`, `OUTROS`)
- Filtro de listagem de entregas por data e plataforma
- Autenticação de usuários com Spring Security e JWT
- Testes automatizados (JUnit e Mockito) para o `ResumoService`

## Autor

**Victor da Silva Santana**  
Estudante de Análise e Desenvolvimento de Sistemas — Anhanguera Educacional