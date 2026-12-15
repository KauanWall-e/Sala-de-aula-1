# Atividade 2 de Java — Respostas das questões 11 a 20

Aluno: Ian Enilson dos Santos Silva

## Questão 11 — Estilo FCC — 2020
**Resposta: b)** Um modelo que define atributos e comportamentos de objetos.
A classe é o molde; o objeto é a instância criada a partir dela.

## Questão 12 — Estilo FGV — 2023
**Resposta: c)** Encapsulamento.
O atributo `saldo` fica protegido (private) e só é alterado pelos métodos públicos `depositar()` e `sacar()`.

## Questão 13 — Estilo VUNESP — 2022
**Resposta: e)** Herança.
`Professor` e `Aluno` herdam os atributos comuns (`nome`, `cpf`) da classe `Pessoa`.

## Questão 14 — Estilo Instituto AOCP — 2024
**Resposta: a)** Polimorfismo.
O mesmo método `emitirSom()` tem comportamentos diferentes em `Cachorro` e `Gato`, por sobrescrita.

## Questão 15 — Estilo Cebraspe — 2021
**Resposta: d)** É uma linguagem visual padronizada utilizada para especificar, visualizar e documentar sistemas.
A UML não é linguagem de programação nem compilador; ela modela o sistema por diagramas.

## Questão 16 — Estilo FCC — 2022
**Resposta: b)** Público, privado e protegido.
Na UML: `+` público, `-` privado e `#` protegido.

## Questão 17 — Estilo FGV — 2023
**Resposta: c)** Os atributos são privados e os métodos apresentados são públicos.
Os atributos têm o sinal `-` (privado) e os métodos têm o sinal `+` (público); `getNome()` retorna `String` e `estudar()` é `void`.

## Questão 18 — Estilo VUNESP — 2024
**Resposta: a)** 1 para 0..*.
Um usuário pode ter nenhum ou vários empréstimos, e cada empréstimo pertence a um único usuário.

## Questão 19 — Estilo Instituto Quadrix — 2023
**Resposta: e)** Diagrama de casos de uso: representa funcionalidades e atores; diagrama de classes: representa classes e relacionamentos; diagrama de sequência: representa interações ao longo do tempo.

## Questão 20
**Resposta: b)** A classe `Cachorro` herda da classe `Animal` e sobrescreve o método `emitirSom()`, fazendo com que a mensagem "Au au!" seja exibida.
A palavra-chave `extends` indica herança e o `@Override` marca a sobrescrita; na execução, vale o método da subclasse.
