# ☕ Atividades de Java — UML, Herança e Polimorfismo

Resolução completa das atividades 01 a 20 de Programação Orientada a Objetos em Java, contemplando:
- **Atividades 01 a 10:** Implementação das classes de domínio com herança (`extends`), construtores com `super`, encapsulamento (`private` + `get`/`set`), sobrescrita (`@Override`), classes `Main` de teste e diagramas UML de classes (em Mermaid no `README.md` de cada atividade + arquivos `.drawio` importáveis diretamente no diagrams.net).
- **Atividades 11 a 20:** Gabarito comentado das questões objetivas de concursos sobre POO e UML.

## 📂 Estrutura do Repositório

```text
euler-meneses-uml-heranca/
├── README.md
├── atividade01/ ... atividade10/
│   ├── <Superclasse>.java
│   ├── <Subclasse1>.java
│   ├── <Subclasse2>.java
│   ├── Main.java
│   ├── diagrama-uml.drawio
│   └── README.md (Diagrama UML visual)
└── questoes-objetivas/
    └── gabarito-atividades-11-a-20.md
```

## 🚀 Como Compilar e Executar

Dentro da pasta raiz:

```bash
javac atividade01/*.java
java atividade01.Main
```

---

## 📝 Gabarito — Atividades 11 a 20 (Questões Objetivas)

| Atividade | Banca / Estilo | Gabarito | Justificativa |
| :--- | :--- | :---: | :--- |
| **Atividade 11** | FCC — 2020 | **b** | Uma classe é a abstração/molde que define a estrutura (atributos) e o comportamento (métodos) dos objetos instanciados a partir dela. |
| **Atividade 12** | FGV — 2023 | **c** | Proteger o estado interno (`private`) e permitir modificações apenas por métodos controlados (`depositar`, `sacar`) define o **encapsulamento**. |
| **Atividade 13** | VUNESP — 2022 | **e** | O compartilhamento de atributos e comportamentos comuns de uma superclasse (`Pessoa`) para subclasses (`Professor`, `Aluno`) é **herança**. |
| **Atividade 14** | Instituto AOCP — 2024 | **a** | **Polimorfismo** permite que uma mesma assinatura de método (`emitirSom()`) execute comportamentos distintos conforme a classe do objeto. |
| **Atividade 15** | Cebraspe — 2021 | **d** | A UML é uma linguagem de modelagem visual padronizada para especificar, visualizar, construir e documentar artefatos de sistemas. |
| **Atividade 16** | FCC — 2022 | **b** | Na notação padrão UML: `+` indica público (`public`), `-` indica privado (`private`) e `#` indica protegido (`protected`). |
| **Atividade 17** | FGV — 2023 | **c** | Na representação apresentada, `nome` e `matricula` têm visibilidade privada (`-`), enquanto `getNome()` e `estudar()` são públicos (`+`). |
| **Atividade 18** | VUNESP — 2024 | **a** | Cada empréstimo pertence a exatamente **1** usuário, e um usuário pode ter zero ou muitos empréstimos (**0..***). |
| **Atividade 19** | Instituto Quadrix — 2023 | **e** | Casos de uso (atores/funcionalidades), classes (estrutura estática e relacionamentos) e sequência (ordem temporal de mensagens). |
| **Atividade 20** | Java / POO | **b** | `Cachorro` estende `Animal` (`extends`) e sobrescreve `emitirSom()` (`@Override`), imprimindo `"Au au!"` ao invocar o método na instância. |
