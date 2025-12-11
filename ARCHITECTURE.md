# 🏗️ Arquitetura de Microsserviços - E-Commerce

## 📐 Visão Geral da Arquitetura

Este projeto implementa uma arquitetura de microsserviços completa seguindo os princípios de Sistemas Distribuídos.

## 🔄 Diagrama de Comunicação

```
┌─────────────┐
│   Cliente   │
└──────┬──────┘
       │
       ▼
┌─────────────────────────────────────┐
│      ORDER-SERVICE (8200/8201)      │
│  - Gerencia pedidos                 │
│  - 2 instâncias (distribuído)       │
│  - BD: order_service                │
│  - Tabelas: tb_order, tb_order_item │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│      PRODUCT-SERVICE (8100)         │
│  - Catálogo de produtos             │
│  - BD: product_service              │
│  - Tabela: tb_product               │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│   CURRENCY-SERVICE (8001/8002)      │
│  - Conversão de moedas              │
│  - 2 instâncias (distribuído)       │
│  - BD: currency_service             │
│  - Tabela: tb_currency              │
└─────────────────────────────────────┘
```

## 🎯 Conceitos de Sistemas Distribuídos Implementados

### 1. Independência de Dados
- Cada microsserviço possui seu próprio banco de dados
- Não há acesso direto entre bancos de dados
- Comunicação apenas via APIs REST

### 2. Escalabilidade Horizontal
- **currency-service**: 2 instâncias (portas 8001 e 8002)
- **order-service**: 2 instâncias (portas 8200 e 8201)
- Todas as instâncias compartilham o mesmo banco de dados
- Permite balanceamento de carga

### 3. Comunicação Síncrona
- RestTemplate para chamadas HTTP entre serviços
- Padrão Request/Response
- Timeout e tratamento de erros

### 4. Versionamento de Banco de Dados
- Flyway para migrações automáticas
- Scripts versionados (V1, V2, ...)
- Controle de concorrência em ambientes distribuídos

### 5. Relacionamento de Dados
- **order-service** implementa relacionamento 1:N
- tb_order ↔ tb_order_item
- Cascade e estratégias de Fetch

## 📊 Modelo de Dados

### Serviço de Moedas (Currency Service)
```sql
tb_currency
├── id (PK)
├── from_currency (moeda de origem)
├── to_currency (moeda de destino)
└── conversion_factor (fator de conversão)
```

### Serviço de Produtos (Product Service)
```sql
tb_product
├── id (PK)
├── name (nome)
├── category (categoria)
├── price (preço em USD)
└── stock (estoque)
```

### Serviço de Pedidos (Order Service)
```sql
tb_order                    tb_order_item
├── id (PK)                 ├── id (PK)
├── customer_name           ├── order_id (FK)
├── order_date              ├── product_id
├── status                  ├── product_name
└── total_amount            ├── quantity
                            ├── unit_price
                            └── subtotal
```

## 🔐 Tratamento de Exceções

Cada microsserviço implementa:
- Exceções customizadas (NotFoundException)
- GlobalExceptionHandler com @RestControllerAdvice
- Respostas padronizadas com timestamp, status e mensagem em português

### Exceções Implementadas:
- **CurrencyNotFoundException**: Moeda não encontrada
- **ProductNotFoundException**: Produto não encontrado
- **OrderNotFoundException**: Pedido não encontrado

## 🚀 Fluxo de Requisição Completo

### Exemplo: Obter Pedido em BRL

1. **Cliente** → `GET /order-service/1/BRL`
2. **Order Service** busca pedido no banco de dados
3. Para cada item do pedido:
   - **Order Service** → `GET /product-service/{productId}/BRL`
   - **Product Service** busca produto no banco de dados
   - **Product Service** → `GET /currency-service/{price}/USD/BRL`
   - **Currency Service** busca taxa de conversão no banco de dados
   - **Currency Service** calcula e retorna valor convertido
   - **Product Service** atualiza preço do produto
   - **Product Service** retorna produto convertido
4. **Order Service** atualiza preços dos itens
5. **Order Service** retorna pedido completo ao cliente

## 📈 Benefícios da Arquitetura

✅ **Escalabilidade**: Cada serviço pode escalar independentemente
✅ **Manutenibilidade**: Código organizado e separado por responsabilidade
✅ **Resiliência**: Falha em um serviço não derruba todo o sistema
✅ **Flexibilidade**: Tecnologias diferentes podem ser usadas em cada serviço
✅ **Deploy Independente**: Cada serviço pode ser atualizado separadamente
✅ **Isolamento de Dados**: Cada serviço gerencia seus próprios dados

## 🛠️ Tecnologias Utilizadas

- **Spring Boot 3.2.1**: Framework principal
- **Spring Data JPA**: Persistência de dados
- **Hibernate**: ORM (Object-Relational Mapping)
- **MySQL 8.0**: Banco de dados relacional
- **Flyway**: Migração e versionamento de banco de dados
- **RestTemplate**: Comunicação HTTP entre serviços
- **Maven**: Gerenciamento de dependências e build
- **Jackson**: Serialização/Deserialização JSON

## 📝 Padrões de Design Aplicados

- **Repository Pattern**: Acesso a dados abstraído
- **Service Layer**: Lógica de negócio isolada
- **DTO/Response Objects**: Transferência de dados entre serviços
- **Exception Handling**: Tratamento centralizado de erros
- **Transient Fields**: Campos não persistidos para metadados (environment, convertedValue)
- **Dependency Injection**: Injeção de dependências via Spring

## 🔄 Flyway - Versionamento de Banco de Dados

### Como Funciona:
1. Na inicialização, o Flyway verifica a tabela `flyway_schema_history`
2. Executa scripts SQL em ordem numérica (V1, V2, V3...)
3. Registra cada migração executada
4. Garante que migrações sejam executadas apenas uma vez

### Estrutura dos Scripts:
```
src/main/resources/db/migration/
├── V1__Create_Table_*.sql      # Criação de tabelas
└── V2__Populate_Table_*.sql    # Inserção de dados
```

## 🌐 Comunicação entre Microsserviços

### RestTemplate
- Cliente HTTP síncrono do Spring
- Usado para fazer requisições REST entre serviços
- Converte automaticamente JSON para objetos Java

### Exemplo de Comunicação:
```java
// Product Service chamando Currency Service
CurrencyResponse response = restTemplate.getForObject(
    "http://localhost:8001/currency-service/{amount}/{from}/{to}",
    CurrencyResponse.class,
    params
);
```

## 📦 Estrutura de Pacotes Detalhada

```
com.ecommerce.{service}/
├── {Service}Application.java       # Classe principal
├── model/                          # Entidades JPA
│   ├── {Entity}.java              # @Entity, @Table
│   └── ...
├── repository/                     # Repositórios
│   └── {Entity}Repository.java    # extends JpaRepository
├── service/                        # Lógica de negócio
│   └── {Entity}Service.java       # @Service
├── controller/                     # Endpoints REST
│   └── {Entity}Controller.java    # @RestController
├── exception/                      # Exceções
│   ├── {Entity}NotFoundException.java
│   └── GlobalExceptionHandler.java # @RestControllerAdvice
└── response/                       # DTOs
    └── {Entity}Response.java      # Para comunicação entre serviços
```

## 🎓 Conceitos Acadêmicos Demonstrados

### Sistemas Distribuídos:
- ✅ Múltiplos processos independentes
- ✅ Comunicação via rede (HTTP/REST)
- ✅ Ausência de memória compartilhada
- ✅ Concorrência e paralelismo

### Banco de Dados:
- ✅ Normalização (3FN)
- ✅ Relacionamentos (1:N)
- ✅ Chaves primárias e estrangeiras
- ✅ Transações ACID

### Engenharia de Software:
- ✅ Separação de responsabilidades
- ✅ Baixo acoplamento
- ✅ Alta coesão
- ✅ Princípios SOLID

## 🔍 Monitoramento e Debug

### Campo Environment:
Cada resposta inclui o campo `environment` mostrando qual porta/instância respondeu:
```json
{
  "id": 1,
  "name": "Produto X",
  "price": 525.00,
  "environment": "8100"
}
```

Isso permite verificar o balanceamento de carga entre instâncias.

## 🚦 Próximos Passos (Melhorias Futuras)

- [ ] Implementar Service Discovery (Eureka)
- [ ] Adicionar API Gateway
- [ ] Implementar Circuit Breaker (Resilience4j)
- [ ] Adicionar autenticação/autorização (Spring Security)
- [ ] Implementar mensageria assíncrona (RabbitMQ/Kafka)
- [ ] Adicionar cache distribuído (Redis)
- [ ] Implementar logs centralizados (ELK Stack)
- [ ] Adicionar métricas e monitoramento (Prometheus/Grafana)
