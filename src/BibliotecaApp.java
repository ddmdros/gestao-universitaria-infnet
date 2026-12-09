import exceptions.IsbnInvalidoException;
import exceptions.LivroDuplicadoException;
import exceptions.LivroInexistenteException;
import models.Acervo;
import models.EstadoConservacao;
import models.Exemplar;
import models.Livro;

import java.util.Optional;
import java.util.Scanner;

public class BibliotecaApp {

    private static final Scanner sc = new Scanner(System.in);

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

    public static void main(String[] args) throws LivroInexistenteException {
        Acervo acervo = new Acervo();
        int opcao;

        do {
            exibeMenu();
            opcao = registraOpcao();

            switch (opcao) {
                case 1:
                    System.out.println("=====CADASTRO DE LIVROS====");
                    System.out.println("Digite o título do livro: ");
                    String titulo = sc.nextLine();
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
                    break;
                case 2:
                    System.out.println("=====CADASTRO DE EXEMPLAR====");
                    System.out.println("Digite o ISBN do exemplar que deseja cadastrar: ");
                    isbn = sc.nextLine();
                    Optional<Livro> resultado = acervo.getLivroDoAcervoComISBN(isbn);
                    if(resultado.isEmpty()){
                        throw new LivroInexistenteException("O código ISBN informado não corresponde a nenhum livro do acervo.");
                    }
                    Livro livro = resultado.get();
                    System.out.println("Selecione o estado de conservação: 1 CONSERVADO\n2 DANIFICADO\n3 EM REPARO\n4 APOSENTADO");
                    int estadoConservacaoInt = sc.nextInt();
                    EstadoConservacao estadoConservacao = null;
                    switch (estadoConservacaoInt){
                        case 1:
                            estadoConservacao = EstadoConservacao.CONSERVADO;
                            break;
                        case 2:
                            estadoConservacao = EstadoConservacao.DANIFICADO;
                            break;
                        case 3:
                            estadoConservacao = EstadoConservacao.EM_REPARO;
                            break;
                        case 4:
                            estadoConservacao = EstadoConservacao.APOSENTADO;
                            break;
                        default:
                            System.out.println("Opção inválida.");
                            break;
                    }
                    if(estadoConservacao != null){
                        Exemplar exemplar = new Exemplar(livro, estadoConservacao);
                    }

                    break;
                case 3:
                    System.out.println("Opção 3");
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
        } while (opcao != 0);

        sc.close();
    }
}