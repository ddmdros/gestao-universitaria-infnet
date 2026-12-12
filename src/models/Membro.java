package models;

public class Membro extends Usuario {
    private TipoMembro tipoMembro;

    public Membro(String nome, String matricula, TipoMembro tipoMembro){
        super(nome, matricula);
        this.tipoMembro = tipoMembro;
    }

    public TipoMembro getTipoMembro() {
        return tipoMembro;
    }

    @Override
    public String toString() {
        return "====" + tipoMembro.name() + "=====\n" +
                super.toString()
                ;
    }
}
