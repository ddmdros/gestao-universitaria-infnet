package models;

public class Exemplar {
    private String codigoPatrimonio;
    private EstadoConservacao estadoConservacao;
    private boolean emprestado;
    private Livro livro;

    private static long qtdExemplaresCriados;

    public Exemplar(Livro livro, EstadoConservacao estadoConservacao ){
        this.livro = livro;
        this.estadoConservacao = estadoConservacao;
        qtdExemplaresCriados++;
        this.codigoPatrimonio = livro.getId() + "-" + qtdExemplaresCriados;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    @Override
    public String toString() {
        return "Exemplar:" +
                "codigoPatrimonio='" + codigoPatrimonio + '\'' +
                ", estadoConservacao=" + estadoConservacao +
                ", emprestado=" + emprestado +
                ", livro=" + livro.getTitulo()
                ;
    }
}
