# Exercicio 5 - Sistema de Delivery de Restaurante

Codigo: `src/Delivery.java`
Login para teste: `cliente@email.com` / senha `1234`

## 1 - Diagrama de objetos com cardinalidades

| Objeto | Relacionamento | Objeto | Cardinalidade |
|---|---|---|---|
| Cliente | realiza | Pedido | 1:N |
| Restaurante | possui | Cardapio | 1:1 |
| Cardapio | contem | Produto | 1:N |
| Pedido | contem | ItemPedido | 1:N |
| ItemPedido | refere-se a | Produto | N:1 |
| Pedido | possui | Pagamento | 1:1 |
| Pedido | possui | Entrega | 1:1 |
| Pedido | e enviado para | Cozinha | N:1 |

```mermaid
erDiagram
    CLIENTE ||--o{ PEDIDO : realiza
    RESTAURANTE ||--|| CARDAPIO : possui
    CARDAPIO ||--|{ PRODUTO : contem
    PEDIDO ||--|{ ITEM_PEDIDO : contem
    PRODUTO ||--o{ ITEM_PEDIDO : "aparece em"
    PEDIDO ||--|| PAGAMENTO : possui
    PEDIDO ||--|| ENTREGA : possui
    COZINHA ||--o{ PEDIDO : recebe
```

## 2 - Regras de negocio

- RN01: o cliente so pode fazer pedido depois de entrar com e-mail e senha validos.
- RN02: se o login estiver errado, o sistema mostra "Usuário ou senha inválidos." e encerra.
- RN03: o pedido precisa ter pelo menos um produto do cardapio.
- RN04: o valor total e a soma dos precos dos produtos escolhidos.
- RN05: pedido abaixo de R$ 50,00 paga taxa de entrega de R$ 8,00.
- RN06: pedido de R$ 50,00 ou mais tem frete gratis.
- RN07: as formas de pagamento aceitas sao PIX, Cartao e Dinheiro.
- RN08: se o pagamento for recusado, o sistema mostra "Pagamento não autorizado." e o pedido nao e registrado.
- RN09: o pedido so vai para a cozinha depois do pagamento aprovado.
- RN10: cada pedido tem um numero unico.

## 3 - Requisitos funcionais

- RF01: o sistema deve permitir login com e-mail e senha.
- RF02: o sistema deve validar as credenciais do cliente.
- RF03: o sistema deve exibir o cardapio com nome e preco dos produtos.
- RF04: o sistema deve permitir que o cliente selecione produtos.
- RF05: o sistema deve calcular o valor total do pedido.
- RF06: o sistema deve aplicar a taxa de entrega ou o frete gratis conforme o valor.
- RF07: o sistema deve permitir escolher a forma de pagamento.
- RF08: o sistema deve validar o pagamento.
- RF09: o sistema deve gerar o numero do pedido.
- RF10: o sistema deve registrar o pedido e enviar para a cozinha.
- RF11: o sistema deve atualizar o status do pedido.
- RF12: o sistema deve exibir as mensagens de erro e de sucesso ao cliente.

## 4 - Requisitos nao funcionais

- RNF01: a senha do cliente deve ser armazenada criptografada.
- RNF02: os dados de pagamento devem trafegar com conexao segura (HTTPS).
- RNF03: o sistema deve responder as acoes do cliente em ate 3 segundos.
- RNF04: o sistema deve funcionar no navegador do computador e do celular.
- RNF05: o sistema deve ficar disponivel durante todo o horario de funcionamento do restaurante.
- RNF06: a interface deve ser simples, para o cliente fazer o pedido em poucos passos.
