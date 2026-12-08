package models;

public class Membro extends Usuario{
    private TipoMembro tipoMembro;

    public Membro(String nome, String matricula, TipoMembro tipoMembro) {
        super(nome, matricula);
        this.tipoMembro = tipoMembro;
    }
}
