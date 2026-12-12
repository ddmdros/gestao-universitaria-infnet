package models;

public abstract class Usuario {
    private final String nome;
    private final String matricula;

    public Usuario(String nome, String matricula){
        this.nome = nome;
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    @Override
    public String toString() {
        return
                "nome='" + nome + '\'' +
                ", matricula='" + matricula + '\''
                ;
    }
}
