# Sistema de Reembolsos

Projeto que fiz no bootcamp de Java com IA da DIO, com apoio de IA, para praticar Padrões de Projeto.

A ideia é simples: você envia um pedido de reembolso e a API responde se ele foi aprovado (e por quem) ou por que foi recusado.

## Regras

Antes de tudo, o pedido precisa passar pela regra da categoria:

- Viagem e hospedagem precisam de comprovante.
- Alimentação vai até R$ 200,00.
- Equipamento precisa de justificativa.

Passando por isso, o valor decide quem aprova: até R$ 500 é o Gestor, até R$ 5.000 o Gerente e até R$ 50.000 o Diretor. Mais que isso, é recusado.

## Padrões que usei

Para não encher o código de `if`, cada categoria ganhou sua própria classe de regra (**Strategy**, na pasta `validacao`).

A aprovação funciona como uma fila: se o Gestor não pode aprovar aquele valor, passa para o Gerente, e assim por diante (**Chain of Responsibility**, na pasta `aprovacao`).

E o controller não precisa saber de nada disso, ele só chama o método `solicitar()` (**Facade**, na pasta `facade`).

## Para rodar

Você vai precisar de Java 17 ou superior e do Maven.

```bash
mvn spring-boot:run
```

Com a aplicação no ar, dá para testar pelo Git Bash:

```bash
curl -X POST http://localhost:8080/reembolsos -H "Content-Type: application/json" \
  -d '{"solicitante":"Ana","categoria":"VIAGEM","valor":1800,"temComprovante":true,"justificativa":null}'
```

E para rodar os testes:

```bash
mvn test
```