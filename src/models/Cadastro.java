package models;

import java.util.HashMap;
import java.util.Map;

public class Cadastro {
    private final Map<String, Membro> cadastroMembros = new HashMap<>();

    void adicionaMembro(Membro membro) {
        cadastroMembros.put(membro.getMatricula(), membro);
    }

    public Map<String, Membro> getCadastroMembros(){
        return Map.copyOf(cadastroMembros);
    }
}
