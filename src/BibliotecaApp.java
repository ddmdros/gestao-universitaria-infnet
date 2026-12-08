import models.Acervo;
import models.Livro;

import java.util.Map;
import java.util.Scanner;

public class BibliotecaApp {

    private static final Scanner sc = new Scanner(System.in);

     public static void exibeMenu() {
        System.out.println("\n*** MENU ***");
        System.out.println("1. Cadastrar livro");
        System.out.println("2. Opção 2");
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

    public static void main(String[] args) {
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
                    System.out.println("Digite o código ISBN do livro: "); // falta validar
                    String isbn = sc.nextLine();

                    try{
                        Livro livro = new Livro(titulo, autor, isbn); // falta validar regra ISBN
                        acervo.adicionaLivro(livro);
                        System.out.printf("Livro \"%s\" incluído com sucesso!%n", livro.getTitulo());
                    }catch (IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }

//                    for (Livro item : acervo.getAcervoLivros().values()){
//                        System.out.println(item);
//                    }

                    System.out.println(acervo.getAcervoLivros());

                    break;
                case 2:
                    System.out.println("Opção 2");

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