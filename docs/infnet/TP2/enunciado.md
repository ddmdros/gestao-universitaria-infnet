# TP2: Teste de Performance [Obrigatório]
**Projeto de Bloco: Desenvolvimento Back-End [26E4_5]** · *Instituto Infnet*

> [!NOTE]
> **Prazo de entrega:** segunda, 14 dez 2026, 23:59 (conferido na página em 2026-12-07).
>
> Texto copiado da página do infnet.online e só formatado: a navegação do site foi removida. Os títulos numerados e os IDs RN01–RN12 são nossos, para referência.

---

Chegamos a uma das etapas de preparação! A cada Teste de Performance (TP) você terá a oportunidade de praticar os conhecimentos adquiridos e receber feedbacks relevantes para o seu aprendizado.

> [!WARNING]
> ### Uso de IAs: Sinal Amarelo 🟡
> Neste trabalho, os alunos têm permissão para usar ferramentas baseadas em IA como apoio à compreensão de conceitos, à análise de alternativas de implementação e à revisão de código. Todas as fontes, incluindo ferramentas de IA, devem ser devidamente citadas. O uso de IA de forma inconsistente com os parâmetros acima será considerado má conduta acadêmica e estará sujeito à aplicação do código disciplinar. Observe que os resultados da IA podem ser tendenciosos e imprecisos. É responsabilidade do aluno garantir que as informações usadas da IA sejam precisas. Aprender como usar ferramentas baseadas em IA de maneira cuidadosa e estratégica contribui para o desenvolvimento das habilidades, refinamento de seu trabalho e prepara o aluno para sua futura carreira.

---

## 1. Contexto

### Sistema de Gestão de Biblioteca Universitária

O sistema de Gestão de Biblioteca Universitária gerencia o acervo de uma biblioteca, incluindo livros e seus exemplares físicos, os membros da comunidade acadêmica (alunos, professores e funcionários) e as operações de consulta, empréstimo, devolução, reserva e cobrança de multas por atraso. O objetivo é facilitar o controle do acervo, organizar a circulação dos exemplares e garantir que as regras de utilização da biblioteca sejam cumpridas.

### Entidades principais

- **Livro** (título, autor e ISBN);
- **Exemplar** (código de patrimônio, estado de conservação e vínculo com um Livro);
- **Membro** (nome, matrícula e tipo: aluno, professor ou funcionário);
- **Empréstimo** (exemplar, membro, data de retirada, prazo de devolução e data efetiva de devolução);
- **Reserva** (livro, membro e data da reserva);
- **Multa** (membro, empréstimo relacionado, valor e situação de pagamento).

### Papéis/atores

- **Membro** (aluno, professor ou funcionário), que pode consultar o acervo, verificar a disponibilidade dos livros, solicitar empréstimos e devoluções e realizar reservas; e
- **Bibliotecário/Administrador**, responsável por cadastrar, consultar, atualizar e remover registros do acervo e dos membros, processar empréstimos e devoluções, gerenciar reservas e registrar e controlar multas por atraso.

### Regras de negócio

- **RN01:** O prazo padrão de cada empréstimo é de 14 dias corridos a partir da data de retirada.
- **RN02:** A multa por atraso é calculada por dia corrido após o prazo de devolução, considerando apenas os dias de atraso até a devolução efetiva do exemplar.
- **RN03:** Cada membro pode ter, no máximo, 3 empréstimos simultâneos ativos.
- **RN04:** Um exemplar somente pode ser emprestado se estiver disponível e em condições adequadas de uso.
- **RN05:** Um exemplar não pode possuir mais de um empréstimo ativo simultaneamente.
- **RN06:** A reserva somente pode ser realizada para um livro que possua exemplares atualmente emprestados, não sendo permitida a reserva quando todos os exemplares estiverem disponíveis.
- **RN07:** A reserva é vinculada ao livro, e não a um exemplar específico, pois pode haver vários exemplares do mesmo título no acervo.
- **RN08:** A devolução deve encerrar o empréstimo ativo correspondente e registrar a data efetiva de devolução.
- **RN09:** Quando a devolução ocorrer após o prazo estabelecido, o sistema deverá calcular a multa proporcional aos dias corridos de atraso e vinculá-la ao membro responsável pelo empréstimo.
- **RN10:** Exemplares danificados ou indisponíveis para uso não podem ser emprestados até que sua condição seja regularizada pelo bibliotecário.
- **RN11:** Somente o Bibliotecário/Administrador pode cadastrar ou alterar os registros do acervo e dos membros, processar operações administrativas e gerenciar multas.
- **RN12:** Os membros devem possuir cadastro válido para realizar empréstimos e reservas.

### Onde o projeto está

No TP1 você levantou os requisitos do sistema especificado, especificou os casos de uso em UML e esboçou um primeiro programa standalone simples, ainda sem classes próprias. Agora o projeto entra na fase de modelagem e implementação orientada a objetos: é hora de transformar os casos de uso em um modelo de classes de verdade, e de implementar esse modelo como código funcional.

Neste TP2, você vai produzir o diagrama de classes do sistema, os diagramas de sequência e comunicação para os cenários principais, e a primeira implementação OOP completa do programa standalone a partir desse modelo.

> [!IMPORTANT]
> A regra de ouro aqui é: o código deriva do modelo, nunca o contrário. Se você perceber que o código que está escrevendo não bate com o diagrama, o diagrama é que deve mudar primeiro, e essa mudança deve ficar registrada.

---

## 2. Tarefa

Seu trabalho neste TP é:

### 1. Modele o diagrama de classes do sistema

Traduza os casos de uso do TP1 em um modelo de classes coerente, com as classes definidas a partir das entidades da especificação do professor e dos requisitos que você levantou, identificando as classes do domínio, seus atributos e métodos, e modelando os relacionamentos entre elas (associação, composição, herança, quando aplicável), de modo que cada caso de uso do TP1 tenha correspondência clara no diagrama.

### 2. Elabore os diagramas de sequência e comunicação

Detalhe como os objetos do seu modelo interagem para realizar os cenários principais: modele o diagrama de sequência de cada um dos cenários levantados no TP1 (no mínimo três, conforme exigido lá), e o diagrama de comunicação equivalente para cada um desses mesmos cenários. Mesmo que a informação se repita em relação ao diagrama de sequência, o exercício de traduzir a mesma interação para as duas notações é deliberado.

### 3. Implemente as classes modeladas com herança e polimorfismo

Escreva o código que realiza o modelo de classes produzido, estruturando-o em classes com construtores, encapsulamento e visibilidade adequada, e aplicando herança e polimorfismo onde o modelo indicar essas relações. Use a IA como par de programação para revisar decisões de design, não para desenhar o modelo por você.

### 4. Trate exceções nos pontos críticos do programa

Torne o programa robusto a entradas e situações inesperadas, implementando tratamento de exceções nos pontos críticos do fluxo.

### 5. Manipule arrays e coleções para representar os dados do domínio

Estruture os dados que exigirem múltiplos itens, utilizando arrays ou coleções apropriadas ao que cada um representa.

### 6. Valide a correspondência entre modelo e código

Verifique que o que você implementou realmente reflete o que você modelou, produzindo um relatório curto de rastreabilidade que ligue cada classe do diagrama à sua implementação correspondente e registre qualquer divergência encontrada, junto com a decisão tomada para resolvê-la.

---

## 3. Instruções de entrega

Você deverá enviar no Moodle:

- Um arquivo **PDF** contendo o diagrama de classes, os diagramas de sequência e comunicação, e o relatório de rastreabilidade modelo-código.
- Um link para o **repositório GitHub** contendo:
  - `docs/`: diagramas UML atualizados
  - `src/`: código-fonte da implementação orientada a objetos
- Um **vídeo** de até 5 minutos demonstrando o programa em execução e explicando como o código implementa o modelo de classes.
- Um arquivo **ZIP** com todos os arquivos citados, para arquivamento institucional.

Todos os arquivos devem estar identificados com seu nome e o código da disciplina.

---

## 4. Orientações para defesa do trabalho em vídeo

- **Utilize uma ferramenta adequada:** É preciso que apareça a tela com seu trabalho e a imagem da sua webcam. Uma sugestão de ferramenta gratuita online para estudantes é o Loom. Caso prefira, existe também a opção de baixar a ferramenta OBS, dentre outras.
- **Escolha um local adequado:** Grave em um ambiente calmo, sem ruídos ou distrações, para garantir boa qualidade de áudio e foco durante a defesa.
- **Webcam ligada:** Certifique-se de que a webcam esteja ativada, com boa iluminação e enquadrando você de forma clara e centralizada.
- **Revise o vídeo:** Assista a gravação para verificar se o vídeo e o áudio estão bons.

Assim que terminar, salve seu trabalho em um arquivo ZIP, nomeando-o conforme a regra “nome_sobrenome_PB_TP2.ZIP” e envie como resposta a este TP.

---

## 5. Rubrica

Competência: **2. Estruturar o dominio do sistema em classes e objetos modelados em UML**. Cada item é avaliado como "Demonstrou" ou "Não demonstrou".

- [ ] O aluno modelou um diagrama de classes coerente com os casos de uso definidos no TP1?
- [ ] O aluno modelou relacionamentos entre classes (associação, composição ou herança) de forma consistente com o domínio especificado?
- [ ] O aluno elaborou diagramas de sequência para todos os cenários definidos no TP1 (mínimo de três)?
- [ ] O aluno elaborou um diagrama de comunicação equivalente para cada cenário de sequência modelado?
- [ ] O aluno implementou classes com encapsulamento e visibilidade adequados aos atributos?
- [ ] O aluno aplicou herança ou polimorfismo onde o modelo de classes indicava essas relações?
- [ ] O aluno implementou tratamento de exceções nos pontos críticos do fluxo do programa?
- [ ] O aluno utilizou arrays ou coleções para representar corretamente os dados do domínio?
- [ ] O aluno produziu um relatório de rastreabilidade ligando cada classe do modelo à sua implementação?
- [ ] O aluno registrou e justificou divergências entre o modelo e o código quando existentes?
- [ ] O aluno demonstrou, no vídeo, domínio técnico das decisões de design tomadas na implementação?
