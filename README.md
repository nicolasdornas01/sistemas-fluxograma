# Sistemas com fluxograma

- `src/Biblioteca.java`: exercicio 1, emprestimo de livros
- `src/CompraOnline.java`: exercicio 2, compra online
- `src/AgendamentoMedico.java`: exercicio 3, agendamento medico
- `src/Estacionamento.java`: exercicio 4, estacionamento
- `src/Delivery.java`: exercicio 5, delivery de restaurante ([diagrama, regras e requisitos](docs/exercicio5-delivery.md))
- `src/ReservaHotel.java`: exercicio 6, reserva de hotel ([diagrama, regras e requisitos](docs/exercicio6-hotel.md))

## Exercicio 1 - Biblioteca

Matriculas para teste: 1001 (ok), 1002 (com multa), 1003 (3 livros). Livros: 10 e 30 (disponiveis), 20 (sem estoque).

```mermaid
flowchart TD
    A([Inicio]) --> B[/Informar matricula/]
    B --> C{Matricula existe?}
    C -- Nao --> D[/Aluno não encontrado./]
    C -- Sim --> E{Tem multa pendente?}
    E -- Sim --> F[/Empréstimo bloqueado por multa./]
    E -- Nao --> G{Ja tem 3 livros?}
    G -- Sim --> H[/Limite de empréstimos atingido./]
    G -- Nao --> I[/Informar codigo do livro/]
    I --> J{Livro disponivel?}
    J -- Nao --> K[/Livro indisponível./]
    J -- Sim --> L[Registrar emprestimo]
    L --> M[Atualizar estoque]
    M --> N[/Empréstimo realizado com sucesso./]
    D --> Z([Fim])
    F --> Z
    H --> Z
    K --> Z
    N --> Z
```

## Exercicio 2 - Compra online

Para testar: cartao com 16 digitos e aprovado, qualquer outro e recusado.

```mermaid
flowchart TD
    A([Inicio]) --> B[/Adicionar produto ao carrinho/]
    B --> C{Adicionar outro?}
    C -- Sim --> B
    C -- Nao --> D[Calcular total da compra]
    D --> E[/Informar nome, CPF, endereco e forma de pagamento/]
    E --> F{Total > R$ 500?}
    F -- Sim --> G[Frete gratis]
    F -- Nao --> H[Somar frete de R$ 25]
    G --> I{Cartao aprovado?}
    H --> I
    I -- Nao --> J[/Pagamento não autorizado./]
    I -- Sim --> K[Gerar numero do pedido]
    K --> L[Registrar compra]
    L --> M[Enviar confirmacao]
    M --> N[/Compra realizada com sucesso./]
    J --> Z([Fim])
    N --> Z
```

## Exercicio 3 - Agendamento medico

CPFs cadastrados para teste: 11111111111 e 22222222222. Cardiologia tem 08:00 e 10:00 livres (09:00 ocupado), Pediatria e Dermatologia estao sem horario.

```mermaid
flowchart TD
    A([Inicio]) --> B[/Informar CPF, nome e especialidade/]
    B --> C{Paciente cadastrado?}
    C -- Nao --> D[/Paciente não cadastrado./]
    C -- Sim --> E{Tem horario livre na especialidade?}
    E -- Nao --> F[/Não há horários disponíveis./]
    E -- Sim --> G[/Mostrar horarios livres/]
    G --> H[/Paciente escolhe o horario/]
    H --> I{Horario ainda disponivel?}
    I -- Nao --> J[/Horário indisponível./]
    I -- Sim --> K[Registrar consulta]
    K --> L[Enviar confirmacao]
    L --> M[/Consulta agendada com sucesso./]
    D --> Z([Fim])
    F --> Z
    J --> Z
    M --> Z
```

## Exercicio 4 - Estacionamento

O estacionamento tem 5 vagas e comeca com 4 ocupadas. Para testar o "Estacionamento lotado.", e so mudar `vagasOcupadas` para 5. Pagamento em dinheiro ou pix sempre aprova; no cartao, aprova se tiver 16 digitos.

Cobranca: ate 1 hora R$ 10,00. Acima disso, R$ 5,00 por hora adicional (hora comecada conta como hora inteira).

```mermaid
flowchart TD
    A([Inicio]) --> B[/Informar placa e tipo do veiculo/]
    B --> C{Tem vaga?}
    C -- Nao --> D[/Estacionamento lotado./]
    C -- Sim --> E[Registrar entrada: horario, placa e tipo]
    E --> F[/Na saida, informar a placa/]
    F --> G[Calcular tempo estacionado]
    G --> H{Passou de 1 hora?}
    H -- Nao --> I[Valor = R$ 10]
    H -- Sim --> J[Valor = R$ 10 + R$ 5 por hora adicional]
    I --> K[/Informar forma de pagamento/]
    J --> K
    K --> L{Pagamento aprovado?}
    L -- Nao --> M[/Pagamento não autorizado./]
    L -- Sim --> N[Registrar pagamento]
    N --> O[/Saída liberada./]
    D --> Z([Fim])
    M --> Z
    O --> Z
```

## Desafio extra

**1. Quais decisoes aparecem no sistema?**
- Biblioteca: a matricula existe? o aluno tem multa? ja tem 3 livros? o livro esta disponivel?
- Compra: adicionar outro produto? o total e maior que R$ 500? o cartao foi aprovado?

**2. Onde existem entradas de dados?**
- Biblioteca: matricula do aluno e codigo do livro.
- Compra: produtos do carrinho (nome, preco, quantidade), nome, CPF, endereco, forma de pagamento e cartao.

**3. Quais processos representam acoes automaticas do sistema?**
- Biblioteca: procurar a matricula, registrar o emprestimo e atualizar o estoque.
- Compra: calcular o total, aplicar ou nao o frete, verificar o cartao, gerar o numero do pedido, registrar a compra e enviar a confirmacao.

**4. Quais mensagens sao exibidas ao usuario?**
- Biblioteca: "Aluno não encontrado.", "Empréstimo bloqueado por multa.", "Limite de empréstimos atingido.", "Livro indisponível." e "Empréstimo realizado com sucesso."
- Compra: "Pagamento não autorizado." e "Compra realizada com sucesso."
