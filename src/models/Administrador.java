package models;

public class Administrador extends Usuario{
    public Administrador(String nome, String matricula){
        super(nome, matricula);
    }

    public void cadastraMembro(Cadastro cadastro, Membro membro){
        cadastro.adicionaMembro(membro);
    }

    @Override
    public String toString() {
        return "====ADMINISTRADOR====\n" +
                super.toString();
    }
}
