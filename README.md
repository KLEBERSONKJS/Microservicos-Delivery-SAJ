# Microservices de Delivery — SAJ

Sistema simples de delivery com 3 microservices, desenvolvido com **Spring Boot**, **Thymeleaf** e **Java 21**.

## Serviços

* **usuario-service** — cadastro de clientes
* **pedido-service** — criação/consulta de pedidos (com Thymeleaf para visualização)
* **pagamento-service** — simulação de cobrança

## Estrutura do Repositório

```
/versao_inicial/      # arquitetura com falhas (anti-patterns)
/versao_refatorada/   # arquitetura com padrões (API Gateway simulado, Circuit Breaker, Bulkhead, IoC)
```

## Portas Padrão

| Serviço           | Porta |
| ----------------- | ----- |
| usuario-service   | 8081  |
| pedido-service    | 8082  |
| pagamento-service | 8083  |
| api-gateway\*     | 8080  |

\*Somente na versão refatorada.

---

## Como Executar Localmente

### Versão Inicial (com falhas)

Execute cada serviço em terminais separados:

```bash
cd versao_inicial/usuario-service && mvn spring-boot:run
cd versao_inicial/pagamento-service && mvn spring-boot:run
cd versao_inicial/pedido-service && mvn spring-boot:run
```

Após inicializar os serviços, acesse a aplicação:

[http://localhost:8082/pedidos/novo](http://localhost:8082/pedidos/novo)

### Versão Refatorada (com padrões)

Execute cada serviço e o API Gateway em terminais separados:

```bash
cd versao_refatorada/usuario-service && mvn spring-boot:run
cd versao_refatorada/pagamento-service && mvn spring-boot:run
cd versao_refatorada/pedido-service && mvn spring-boot:run
cd versao_refatorada/api-gateway && mvn spring-boot:run
```

Após inicializar os serviços, acesse a aplicação pelo API Gateway:

[http://localhost:8080/api/pedidos/novo](http://localhost:8080/api/pedidos/novo)

---

## Observações

* A versão refatorada inclui padrões de arquitetura como **Circuit Breaker** e **Bulkhead**, além de **IoC**.
* O Thymeleaf é utilizado apenas no **pedido-service** para renderizar as páginas web.
