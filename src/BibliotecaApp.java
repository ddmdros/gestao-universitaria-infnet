import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

     public static void exibeMenu() {
        System.out.println("\n*** MENU ***");
        System.out.println("1. Calcular prazo de devolução");
        System.out.println("2. Validar empréstimo");
        System.out.println("3. Calcular multa");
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
        int opcao;

        do {
            exibeMenu();
            opcao = registraOpcao();

            switch (opcao) {
                case 1:
                    break;
                case 2:
                    break;
                case 3:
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