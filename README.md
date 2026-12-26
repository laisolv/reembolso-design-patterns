# Sistema de Reembolsos: Padrões de Projeto em Java

Projeto de estudo em Spring Boot (Java 17+) que valida e aprova pedidos de reembolso.

## Padrões aplicados

| Padrão | Onde | Problema que resolve |
|---|---|---|
| Strategy | `validacao/` | Cada categoria tem sua regra, sem `if/else` por categoria |
| Chain of Responsibility | `aprovacao/` | Quem envia o pedido não precisa saber quem aprova |
| Facade | `facade/` | Um único método esconde validação e aprovação |

## Fluxo

```mermaid
flowchart LR
    P[Pedido] --> F[ReembolsoFacade] --> V{Regra válida?}
    V -- não --> R[Recusado]
    V -- sim --> G[Gestor até 500] --> M[Gerente até 5.000] --> D[Diretor até 50.000] --> X[Recusado]
```

Cada aprovador decide se o valor está na sua alçada; se não, repassa ao próximo.

## Regras

- Viagem: exige comprovante.
- Alimentação: até R$ 200,00 por pedido.
- Equipamento: exige justificativa.

## Como executar

```bash
mvn spring-boot:run
mvn test
```

```bash
curl -X POST http://localhost:8080/reembolsos -H "Content-Type: application/json" \
  -d '{"solicitante":"Ana","categoria":"VIAGEM","valor":1800,"temComprovante":true,"justificativa":null}'
```
