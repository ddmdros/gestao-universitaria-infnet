## Pendências
| ID | Pendência | Status | Comentário |
|---|---|---|---|
| P01 | RN07 não tem cobertura de RF  | Aberto | |
| P02 | ~~Conflito: quem cria a multa? O sistema? O administrador?~~ | Resolvido |  Resolvido pela D06: o sistema cria a multa, e o administrador apenas consulta e marca como paga | 
| P03 | ~~RF19 não diz "14 dias" nem cita a D01. O RF24 também depende da D01 (dia 0), e a origem dele não a lista.~~ | Resolvido | RF19 foi atualizado |
| P04 | ~~RF07 só prevê "regularizar" a condição do exemplar. Nenhum RF prevê marcar um exemplar como danificado ou indisponível. O RF06 cobre isso de forma implícita.~~ | Resolvido | O RF06 passou a cobrir o estado de conservação, o RF07 foi fundido (ID mantido tachado) e a E02 ganhou os quatro estados |
| P05 | ~~RF28 usa "disponível" e a D02 usa "não danificado". Os dois precisam do mesmo termo no glossário.~~ | Resolvido | Termos adicionados ao glossário |
| P06 | Glossário. Os cinco termos adiados (condição adequada, disponível, ~~empréstimo ativo,~~ cadastro válido, solicitação) aparecem em RF13–RF17 e RF28. RNFs mensuráveis dependem deles. | Aberto | |
| P07 | Ciclo de vida da reserva: falta definir a ordem da fila e o que acontece na devoluição do livro reservado. E04 nao tem estado | Aberto | |
| P08 | Remoção (RF08, RF12) com pendências. Não está dito o que fazer ao remover um membro ou exemplar com empréstimo ativo, multa ou reserva. | Aberto | |
| P09 | ~~Multa não paga. Ela bloqueia novos empréstimos? O enunciado não diz. Registrar como suposição.~~| Resolvido | Bloqueia quando o membro deve R$25,00 ou mais. (RN15) |
| P10 | Exemplar devolvido danificado. | Aberto | |
| P11 | Reservas duplicadas. Ex.: membro reservando um livro que ele mesmo já tem emprestado. | Aberto | |
| P12  | ~~Oito RFs dizem "somente administrador", mas nada foi definido sobre autenticação~~ | Revista e resolvida | ~~Seção de verificação e login criada em RF; distinçao entre bibliotecário e administrador de credenciais criada~~ Administrador, que herda de usuário, passa a fazer a validação de credenciais |
| P13 | Falta criar os UC07 e 08 | Aberto | Fica para o TP2 |
| P14 | ~~Definir campos obrigatórios de livro~~ e exemplar | Resolvido | Fica para o TP2 |
| P15 | ~~Definir por qual atributo livros e exemplares serão identificados pelo sistema~~ | Resolvido | exemplares por codigoPatrimonio : String e livros com id : String |
| P16 | Escrever casos de uso faltantes (UC04-UC08) | Aberto | Fica para o TP2 |
| P17 | No UC03.1 do TP1, 2a2 e 4a1 voltam ao passo 1, e o programa volta ao menu. | Aberto | |
| P18 | Livro com buraco no ID: mudar a geração do ID | Aberto | |
| P19 | Refatorar diagrama de classes, que está muito grande. | Aberto | |
| P20 | Refatorar MenuConsole, que tem muitas responsabilidades | Aberto | |
| P21 | ~~Implementar GeradorDadosSinteticos~~ | Resolvido | Em 10/12/2026 |
| P22 | ~~Implementar opção de visualizar acervo~~ | Resolvido | Em 10/12/2026 |
| P23 | Implementar Cadastro Usuario | Aberto | |
| P24 | Implementar UC01 | Aberto | |
| P25 | Implementar UC02 | Aberto | |
