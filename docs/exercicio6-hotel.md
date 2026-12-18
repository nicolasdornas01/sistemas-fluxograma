# Exercicio 6 - Sistema de Reserva de Hotel

Codigo: `src/ReservaHotel.java`
Para teste: Belo Horizonte tem os quartos 101 (2 pessoas) e 102 (4 pessoas) livres. Salvador esta sem quarto livre. Datas no formato dd/mm/aaaa.

## 1 - Diagrama de objetos com cardinalidades

| Objeto | Relacionamento | Objeto | Cardinalidade |
|---|---|---|---|
| RedeHoteis | possui | Hotel | 1:N |
| Hotel | fica em | Cidade | N:1 |
| Hotel | possui | Quarto | 1:N |
| Hospede | realiza | Reserva | 1:N |
| Reserva | possui | Quarto | N:1 |
| Reserva | possui | Pagamento | 1:1 |
| Reserva | gera | Hospedagem | 1:1 |

```mermaid
erDiagram
    REDE_HOTEIS ||--|{ HOTEL : possui
    CIDADE ||--o{ HOTEL : tem
    HOTEL ||--|{ QUARTO : possui
    HOSPEDE ||--o{ RESERVA : realiza
    QUARTO ||--o{ RESERVA : "e reservado em"
    RESERVA ||--|| PAGAMENTO : possui
    RESERVA ||--|| HOSPEDAGEM : gera
```

## 2 - Regras de negocio

- RN01: para pesquisar, o usuario precisa informar cidade, check-in, check-out e quantidade de hospedes.
- RN02: a data de check-out tem que ser depois da data de check-in.
- RN03: so aparecem quartos livres da cidade escolhida que comportem a quantidade de hospedes.
- RN04: se nao houver quarto, o sistema mostra "Nenhum quarto disponível."
- RN05: o valor total e o numero de diarias vezes o valor da diaria do quarto.
- RN06: reserva com mais de 5 diarias ganha 10% de desconto.
- RN07: se o pagamento for recusado, o sistema mostra "Pagamento recusado." e a reserva nao e criada.
- RN08: depois de reservado, o quarto fica indisponivel para essas datas.
- RN09: toda reserva confirmada gera um codigo unico e um e-mail de confirmacao.

## 3 - Requisitos funcionais

- RF01: o sistema deve permitir informar cidade, check-in, check-out e quantidade de hospedes.
- RF02: o sistema deve pesquisar os quartos disponiveis.
- RF03: o sistema deve exibir a lista de quartos com capacidade e valor da diaria.
- RF04: o sistema deve permitir escolher um quarto.
- RF05: o sistema deve calcular o numero de diarias e o valor total.
- RF06: o sistema deve aplicar o desconto de 10% quando passar de 5 diarias.
- RF07: o sistema deve permitir escolher a forma de pagamento.
- RF08: o sistema deve validar o pagamento.
- RF09: o sistema deve gerar a reserva e registrar a hospedagem.
- RF10: o sistema deve enviar a confirmacao por e-mail.
- RF11: o sistema deve exibir as mensagens de erro e de sucesso.

## 4 - Requisitos nao funcionais

- RNF01: os dados de pagamento devem trafegar com conexao segura (HTTPS).
- RNF02: a pesquisa de quartos deve retornar em ate 3 segundos.
- RNF03: o sistema deve ficar disponivel 24 horas por dia.
- RNF04: o sistema deve funcionar no computador e no celular.
- RNF05: o e-mail de confirmacao deve ser enviado em ate 5 minutos.
- RNF06: o sistema deve impedir que dois hospedes reservem o mesmo quarto na mesma data.
