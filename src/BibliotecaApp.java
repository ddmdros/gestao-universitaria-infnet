import models.Acervo;
import ui.MenuConsole;

public class BibliotecaApp {

    public static void main(String[] args) {

        new MenuConsole(new Acervo()).executa();

    }
}