# TP2 do Projeto de Bloco: Desenvolvimento Back-End [26E4_5]
Aluno: Diogo de Souza Medeiros
Data: 07 de dezembro de 2026
Professor: Orlando Fonseca Guilarte
Instituto INFNET
Link para o repositório: https://github.com/ddmdros/gestao-universitaria-infnet

## Introdução

Projeto avaliativo integrado à disciplina de Projeto de Bloco do curso de Engenharia de Software. Neste projeto, o aluno deve desenvolver um sistema para uma biblioteca universitária fictícia. Ver [Enunciado do TP2](enunciado.md).


## Diagramas
### Diagrama de classes

#### Visão geral

![Diagrama de classes: visão geral](../../diagramas/images/diagrama-classes.png)

#### Acervo

![Diagrama de classes: acervo](../../diagramas/images/classes-acervo.png)

#### Usuários

![Diagrama de classes: usuários](../../diagramas/images/classes-usuarios.png)

#### Interface (ui)

![Diagrama de classes: ui](../../diagramas/images/classes-ui.png)

#### Utilitários (utils)

![Diagrama de classes: utils](../../diagramas/images/classes-utils.png)

#### Exceções (exceptions)

![Diagrama de classes: exceptions](../../diagramas/images/classes-exceptions.png)

### Diagramas de sequência

#### UC03-1

![Diagrama de sequência: UC03-1](../../diagramas/images/diagrama-sequencia-UC03-1.png)

#### UC03-2

![Diagrama de sequência: UC03-2](../../diagramas/images/diagrama-sequencia-UC03-2.png)
## Rastreabilidade modelo-código

Elenca Decisões de Modelagem (DM) de itens que divergem entre o planejamento (diagramas) e implementação (código).

| ID   | Descrição                                                                                                                                                                                                                                                         |
|------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| DM01 | Optei por não inserir métodos privados no diagrama de classes para não poluir tanto o diagrama.                                                                                                                                                                   |
| DM02 | ISBN-10 e ISBN-13 do mesmo livro passam como dois. É um problema conhecido. O sistema aceita as duplicatas. Minha ideia de solução definitiva é converter ISBN-10 em ISBN-13 direto no construtor e padronizar tudo como ISBN-13, mas isso foge do escopo do TP2. |
| DM03 | Não incluí o BibliotecaApp no diagrama de classes para fins de economia de espaço.                                                                                                                                                                                |
| DM04 | Omiti as setas das exceções, pois o diagrama de classes estava muito poluído.                                                                                                                                                                                     |
| DM05 | Omiti o modificador `final` dos atributos e os métodos `toString()` dos diagramas de classes. (A exceção são os `toString()` das classes que demonstram polimorfismo e herança)                                                                                   |
| DM06 | Omiti getters, setters e construtores do diagrama de classes.                                                                                                                                                                                                     |


