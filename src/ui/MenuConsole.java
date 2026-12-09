package ui;

import exceptions.IsbnInvalidoException;
import exceptions.LivroDuplicadoException;
import exceptions.LivroInexistenteException;
import models.*;

public class MenuConsole {
    private final EntradaConsole entradaConsole;
    private final AcervoConsole acervoConsole;
    private final Acervo acervo;

    public MenuConsole(EntradaConsole entradaConsole, Acervo acervo) {
        this.entradaConsole = entradaConsole;
        this.acervo = acervo;
        this.acervoConsole = new AcervoConsole(entradaConsole, acervo);
    }

    public void executa() throws LivroInexistenteException, IsbnInvalidoException, LivroDuplicadoException {
        int opcao;
        do {
            exibeMenu();
            opcao = entradaConsole.leOpcao();
            switch (opcao) {
//                case 1 -> criarCredenciais();
//                case 2 -> realizarAutenticacao();
                case 3 -> acervoConsole.cadastrarLivro();
                case 4 -> acervoConsole.cadastrarExemplar();
//                case 5 -> atualizarLivro();
//                case 6 -> atualizarExemplar();
//                case 7 -> removerLivro();
//                case 8 -> removerExemplar();
//                case 9 -> realizarEmprestimo();
//                case 10 -> gerarDadosSinteticos();
                case 0 -> System.out.println("Encerrando o programa...");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    public static void exibeMenu() {
        System.out.println("\n*** MENU ADM***");
        System.out.println("1. Cadastrar credenciais [NÃO IMPLEMENTADO]");
        System.out.println("2. Realizar autenticação [NÃO IMPLEMENTADO]");
        System.out.println("3. Cadastrar livro");
        System.out.println("4. Cadastrar exemplar");
        System.out.println("5. Atualizar livro [NÃO IMPLEMENTADO]");
        System.out.println("6. Atualizar exemplar [NÃO IMPLEMENTADO]");
        System.out.println("7. Remover livro [NÃO IMPLEMENTADO]");
        System.out.println("8. Remover exemplar [NÃO IMPLEMENTADO]");
        System.out.println("9. Realizar empréstimo [NÃO IMPLEMENTADO]");
        System.out.println("10. Gerar dados sintéticos");
        System.out.println("0. Sair\n");
    }

//    private void gerarDadosSinteticos() throws LivroInexistenteException, IsbnInvalidoException, LivroDuplicadoException {
//        GeradorDadosSinteticos.populaAcervo(acervo);
//
//    }



//    private void criarCredenciais(){
//
//
//    }

}