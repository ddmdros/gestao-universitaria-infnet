package ui;

import exceptions.IsbnInvalidoException;
import exceptions.LivroInexistenteException;
import models.*;

public class MenuConsole {
    private final EntradaConsole entradaConsole;
    private final AcervoConsole acervoConsole;
    private final DadosSinteticosConsole dadosSinteticosConsole;
    private final Acervo acervo;

    public MenuConsole(EntradaConsole entradaConsole, Acervo acervo) {
        this.entradaConsole = entradaConsole;
        this.acervo = acervo;
        this.acervoConsole = new AcervoConsole(entradaConsole, acervo);
        this.dadosSinteticosConsole = new DadosSinteticosConsole(entradaConsole, acervo);
    }

    public void executa() throws LivroInexistenteException, IsbnInvalidoException {
        int opcao;
        do {
            exibeMenu();
            opcao = entradaConsole.leOpcao();
            switch (opcao) {
                case 1 -> acervoConsole.cadastrarLivro();
                case 2 -> acervoConsole.cadastrarExemplar();
                case 3 -> dadosSinteticosConsole.gerarDadosSinteticos();
                case 4 -> acervoConsole.imprimeAcervo(acervo);
// TODO
//                case x -> atualizarLivro();
//                case x -> atualizarExemplar();
//                case x -> removerLivro();
//                case x -> removerExemplar();
//                case x -> realizarEmprestimo();
//                case x -> criarCredenciais();
//                case x -> realizarAutenticacao();
                case 0 -> System.out.println("Encerrando o programa...");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    public static void exibeMenu() {
        System.out.println("\n*** MENU ADM***");
        System.out.println("1. Cadastrar livro");
        System.out.println("2. Cadastrar exemplar");
        System.out.println("3. Gerar dados sintéticos");
        System.out.println("4. Imprimir acervo");
        System.out.println("0. Sair\n");
    }
}