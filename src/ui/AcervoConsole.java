package ui;

import exceptions.IsbnInvalidoException;
import exceptions.LivroDuplicadoException;
import exceptions.LivroInexistenteException;
import models.Acervo;
import models.EstadoConservacao;
import models.Exemplar;
import models.Livro;

public class AcervoConsole {
    private final EntradaConsole entradaConsole;
    private final Acervo acervo;

    public AcervoConsole(EntradaConsole entradaConsole, Acervo acervo) {
        this.entradaConsole = entradaConsole;
        this.acervo = acervo;
    }
    public void cadastrarLivro() {
        System.out.println("=====CADASTRO DE LIVROS====");
        while (true) {
            String titulo = entradaConsole.leLinha("Digite o título do livro (ou 0 para sair): ");
            if (titulo.strip().equals("0")) {
                return;
            }
            String autor = entradaConsole.leLinha("Digite o autor do livro: ");
            String isbn = entradaConsole.leLinha("Digite o código ISBN do livro: ");
            try {
                Livro livro = new Livro(titulo, autor, isbn);
                acervo.adicionaLivro(livro);
                System.out.printf("Livro \"%s\" incluído com sucesso!%n", livro.getTitulo());
            } catch (IllegalArgumentException | IsbnInvalidoException | LivroDuplicadoException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void cadastrarExemplar() {
        System.out.println("=====CADASTRO DE EXEMPLAR====");
        while (true){
            String isbn = entradaConsole.leLinha("Digite o ISBN do exemplar que deseja cadastrar (ou 0 para sair): ");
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
        return switch (entradaConsole.leOpcao()) {
            case 1 -> EstadoConservacao.CONSERVADO;
            case 2 -> EstadoConservacao.DANIFICADO;
            case 3 -> EstadoConservacao.EM_REPARO;
            case 4 -> EstadoConservacao.APOSENTADO;
            default -> null;
        };
    }

    public void imprimeAcervo(Acervo acervo){
        if(!acervo.getAcervoLivros().isEmpty()){
            System.out.println("=======LIVROS======");
            for (Livro existente : acervo.getAcervoLivros().values()){
                System.out.println(existente);
            }
            System.out.println("=======EXEMPLARES=======");
            for (Livro existente : acervo.getAcervoLivros().values()){
                existente.getExemplares().forEach(System.out::println);
            }
        } else{
            System.out.println("O acervo está vazio. Inclua livros e/ou exemplares primeiro.");
        }

    }
}
