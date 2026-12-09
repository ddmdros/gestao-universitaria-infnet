import exceptions.IsbnInvalidoException;
import exceptions.LivroDuplicadoException;
import exceptions.LivroInexistenteException;
import models.Acervo;
import models.CadastroUsuario;
import ui.EntradaConsole;
import ui.MenuConsole;

import java.util.Scanner;

public class BibliotecaApp {

    public static void main(String[] args) throws LivroInexistenteException, IsbnInvalidoException, LivroDuplicadoException {

        try (Scanner sc = new Scanner(System.in)) {
            EntradaConsole entradaConsole = new EntradaConsole(sc);
            Acervo acervo = new Acervo();
            new MenuConsole(entradaConsole, acervo).executa();
        }

    }
}