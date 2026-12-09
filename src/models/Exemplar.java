package models;

public class Exemplar {
    private String codigoPatrimonio;
    private EstadoConservacao estadoConservacao;
    private boolean emprestado;
    private Livro livro;

    public Exemplar(Livro livro, EstadoConservacao estadoConservacao ){
        this.livro = livro;
//        this.codigoPatrimonio = codigoDePatrimonio;
        this.estadoConservacao = estadoConservacao;
    }

}
