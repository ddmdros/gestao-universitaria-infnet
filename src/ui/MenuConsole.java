package ui;

import exceptions.IsbnInvalidoException;
import exceptions.LivroDuplicadoException;
import exceptions.LivroInexistenteException;
import models.Acervo;
import models.EstadoConservacao;
import models.Exemplar;
import models.Livro;

import java.util.Scanner;

public class MenuConsole {
    private static final Scanner sc = new Scanner(System.in);
    private final Acervo acervo;

    public MenuConsole(Acervo acervo) {
        this.acervo = acervo;
    }

    public void executa() {
        int opcao;
        do {
            exibeMenu();
            opcao = registraOpcao();
            switch (opcao) {
                case 1 -> cadastrarLivro();
                case 2 -> cadastrarExemplar();
                case 0 -> System.out.println("Encerrando o programa...");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
        sc.close();
    }

    public static void exibeMenu() {
        System.out.println("\n*** MENU ***");
        System.out.println("1. Cadastrar livro");
        System.out.println("2. Cadastrar exemplar");
        System.out.println("3. Opção 3");
        System.out.println("0. Sair\n");
    }

    public static int registraOpcao() {
        System.out.print("Escolha uma opção: ");
        String entrada = sc.nextLine().strip();

        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void cadastrarLivro() {
        System.out.println("=====CADASTRO DE LIVROS====");
        while (true) {
            System.out.println("Digite o título do livro (ou 0 para sair): ");
            String titulo = sc.nextLine();
            if (titulo.strip().equals("0")) {
                return;
            }
            System.out.println("Digite o autor do livro: ");
            String autor = sc.nextLine();
            System.out.println("Digite o código ISBN do livro: ");
            String isbn = sc.nextLine();
            try {
                Livro livro = new Livro(titulo, autor, isbn);
                acervo.adicionaLivro(livro);
                System.out.printf("Livro \"%s\" incluído com sucesso!%n", livro.getTitulo());
            } catch (IllegalArgumentException | IsbnInvalidoException | LivroDuplicadoException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void cadastrarExemplar() {
        System.out.println("=====CADASTRO DE EXEMPLAR====");
        while (true){
            System.out.println("Digite o ISBN do exemplar que deseja cadastrar (ou 0 para sair): ");
            String isbn = sc.nextLine();
            if(isbn.strip().equals("0")) {
                return;
            }
            EstadoConservacao estadoConservacao = leEstadoConservacao();
            if (estadoConservacao == null) {
                System.out.println("Opção inválida.");
                continue;
            }
            try {
                Exemplar exemplar = acervo.adicionaExemplar(isbn, estadoConservacao);
                System.out.printf("Exemplar nº %s cadastrado com sucesso!%n", exemplar.getCodigoPatrimonio());
            } catch (LivroInexistenteException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private EstadoConservacao leEstadoConservacao() {
        System.out.println("Selecione o estado de conservação:\n1 CONSERVADO\n2 DANIFICADO\n3 EM REPARO\n4 APOSENTADO");
        return switch (registraOpcao()) {
            case 1 -> EstadoConservacao.CONSERVADO;
            case 2 -> EstadoConservacao.DANIFICADO;
            case 3 -> EstadoConservacao.EM_REPARO;
            case 4 -> EstadoConservacao.APOSENTADO;
            default -> null;
        };
    }

}