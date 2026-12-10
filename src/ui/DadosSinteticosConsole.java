package ui;

import exceptions.IsbnInvalidoException;
import exceptions.LivroDuplicadoException;
import exceptions.LivroInexistenteException;
import models.Acervo;
import utils.GeradorDadosSinteticos;

public class DadosSinteticosConsole {
    private final EntradaConsole entradaConsole;
    private final Acervo acervo;

    public DadosSinteticosConsole(EntradaConsole entradaConsole, Acervo acervo) {
        this.entradaConsole = entradaConsole;
        this.acervo = acervo;
    }
    public void gerarDadosSinteticos() throws LivroInexistenteException, IsbnInvalidoException {
        System.out.println("====GERAÇÃO DE DADOS SINTÉTICOS====");
            System.out.println("1 Gerar acervo sintético\n2 Gerar cadastro de usuários sintético [WIP]\n0 Sair");
        if (entradaConsole.leOpcao() == 1) {
            try{
                gerarAcervoSintetico();
            }catch (LivroDuplicadoException e){
                System.out.println("Não é possível gerar o mesmo acervo sintético duas vezes.");
                System.out.println("Voltando ao menu...");
            }
//                [TODO] case 2 -> gerarCadastroSintetico();
        }
    }

    private void gerarAcervoSintetico() throws LivroInexistenteException, IsbnInvalidoException, LivroDuplicadoException {
        GeradorDadosSinteticos.populaAcervo(acervo);
        System.out.println("Acervo sintético carregado com sucesso!");
    }
}
