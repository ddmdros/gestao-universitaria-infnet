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

#### UC01

![Diagrama de sequência: UC01](../../diagramas/images/diagrama-sequencia-UC01.png)

#### UC03-1

![Diagrama de sequência: UC03-1](../../diagramas/images/diagrama-sequencia-UC03-1.png)

#### UC03-2

![Diagrama de sequência: UC03-2](../../diagramas/images/diagrama-sequencia-UC03-2.png)

## Rastreabilidade modelo-código

Aponta o caminho de cada classe a partir do `src/`:

| Classe no diagrama          | Arquivo em `src/`                                                                                         | Situação                                        |
|-----------------------------|-----------------------------------------------------------------------------------------------------------|-------------------------------------------------|
| `Livro`                     | [`src/models/Livro.java`](../../../src/models/Livro.java)                                                 | Conforme, com omissões (DM03, DM04, DM05)       |
| `Exemplar`                  | [`src/models/Exemplar.java`](../../../src/models/Exemplar.java)                                           | Conforme, com omissões (DM04, DM05)             |
| `Acervo`                    | [`src/models/Acervo.java`](../../../src/models/Acervo.java)                                               | Conforme, com omissões (DM03, DM04, DM05)       |
| `EstadoConservacao`         | [`src/models/EstadoConservacao.java`](../../../src/models/EstadoConservacao.java)                         | Conforme                                        |
| `TipoMembro`                | [`src/models/TipoMembro.java`](../../../src/models/TipoMembro.java)                                       | Conforme                                        |
| `Usuario`                   | [`src/models/Usuario.java`](../../../src/models/Usuario.java)                                             | Conforme, com omissões (DM04, DM05)             |
| `Administrador`             | [`src/models/Administrador.java`](../../../src/models/Administrador.java)                                 | Conforme                                        |
| `Cadastro`                  | [`src/models/Cadastro.java`](../../../src/models/Cadastro.java)                                           | Conforme, com omissões (DM04, DM05)             |
| `Membro`                    | [`src/models/Membro.java`](../../../src/models/Membro.java)                                               | Conforme, com omissões (DM05)                   |
| `AcervoConsole`             | [`src/ui/AcervoConsole.java`](../../../src/ui/AcervoConsole.java)                                         | Conforme, com omissões (DM04, DM05)             |
| `DadosSinteticosConsole`    | [`src/ui/DadosSinteticosConsole.java`](../../../src/ui/DadosSinteticosConsole.java)                       | Conforme, com omissões (DM01, DM04, DM05, DM07) |
| `EntradaConsole`            | [`src/ui/EntradaConsole.java`](../../../src/ui/EntradaConsole.java)                                       | Conforme, com omissões (DM04, DM05)             |
| `MenuConsole`               | [`src/ui/MenuConsole.java`](../../../src/ui/MenuConsole.java)                                             | Conforme, com omissões (DM04, DM05)             |
| `GeradorDadosSinteticos`    | [`src/utils/GeradorDadosSinteticos.java`](../../../src/utils/GeradorDadosSinteticos.java)                 | Conforme, com omissões (DM07)                   |
| `ValidadorIsbn`             | [`src/utils/ValidadorIsbn.java`](../../../src/utils/ValidadorIsbn.java)                                   | Conforme, com omissões (DM01)                   |
| `IsbnInvalidoException`     | [`src/exceptions/IsbnInvalidoException.java`](../../../src/exceptions/IsbnInvalidoException.java)         | Conforme, com omissões (DM05)                   |
| `LivroDuplicadoException`   | [`src/exceptions/LivroDuplicadoException.java`](../../../src/exceptions/LivroDuplicadoException.java)     | Conforme, com omissões (DM05)                   |
| `LivroInexistenteException` | [`src/exceptions/LivroInexistenteException.java`](../../../src/exceptions/LivroInexistenteException.java) | Conforme, com omissões (DM05)                   |

## Decisões de Modelagem (DMs)

Elenca Decisões de Modelagem (DM) de itens que divergem entre o planejamento (diagramas) e implementação (código).

| ID   | Descrição                                                                                                                                                                                                     |
|------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| DM01 | Optei por não inserir métodos privados no diagrama de classes para não poluir tanto o diagrama (exceto `isbnValido` e `leEstadoConservacao`, que aparecem nas sequências).                                    |
| DM02 | Não incluí o `BibliotecaApp` no diagrama de classes porque ela só tem o `main`.                                                                                                                               |
| DM03 | Não marquei no diagrama quem lança as exceções, pois marcar isso criaria setas que cruzariam o diagrama.                                                                                                      |
| DM04 | Omiti o modificador `final` dos atributos e os métodos `toString()` dos diagramas de classes. (A exceção são os `toString()` das classes que demonstram polimorfismo e herança)                               |
| DM05 | Omiti getters e construtores do diagrama de classes (exceto os construtores de `Livro`, `Exemplar`, `Membro` e `Administrador`, pois é interessante demonstrar quais campos são obrigatórios nessas classes). |
| DM06 | O diagrama de classes estava ficando grande e, por isso, muitas informações importantes estavam ficando de fora. Refatorei e dividi em cinco subdiagramas.                                                    |
| DM07 | Em `GeradorDadosSinteticos`, omiti a seta vinda de `DadosSinteticosConsole`, pois ela cruzava linhas no diagrama. Omiti `testeCriaUsuarios()` e `main()`, pois são temporários.                               |
| DM08 | `EntradaConsole` não aparece nas sequências, ele só lê o teclado. É uma abstração deliberada para fins de simplificação.                                                                                      |
| DM09 | O diagrama `diagrama-sequencia-UC01.puml` só implementa o passo 3 do UC01. |

## Uso de ferramentas de IA

Conforme a regra do sinal amarelo, uso de IA apenas como apoio à aprendizagem. Nenhum código foi gerado por IA para ser entregue, e as justificativas deste relatório são minhas.

| Ferramenta                           | Onde             | Finalidade                                                                                                                                                                                                                                                                                              |
|--------------------------------------|------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Claude Code (modelo Claude Opus 5.5) | Todo o TP2       | Revisar o código que escrevi contra o enunciado e a rubrica, apontar erros e explicar os conceitos envolvidos.<br/>Me ajudar a interpretar o enunciado da primeira questão, que estava ambíguo.<br/>Revisar a clareza do relatório e garantir que ele está em conformidade com o código correspondente. |
| Idem                                 | Todo o relatório | Pedi para fazer a edição de formatação e edição visual (usar crase nos códigos para deixar o .md mais bonitinho e visualmente organizado). Também deixei corrigir erros de digitação bobos e a indentação dos títulos. A IA NÃO escreveu nenhuma parte do relatório ou do código por mim.               |
| Idem                                 | Todo o projeto   | Pedi para ele me ajudar a revisar o que eu tenho pronto e comparar com as rubricas do projeto para garantir que entreguei tudo corretamente                                                                                                                                                             |
| Idem                                 | Relatório        | Pedi para a IA converter meu .md num .pdf seguindo os moldes do template INFNET.                                                                                                                                                                                                                        |
| Idem                                 | Relatório        | Pedi para a IA formatar o pdf                                                                                                                                                                                                                                                                           |
| Idem                                 | .zip             | Pedi para a IA preparar o zip do projeto e conferir tudo antes de eu enviar.                                                                                                                                                                                                                            |
