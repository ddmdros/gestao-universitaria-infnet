package models;

import java.util.HashMap;
import java.util.Map;

public class Acervo {
    private final Map<String, Livro> acervoLivros = new HashMap<>();

    public void adicionaLivro(Livro livro){
        acervoLivros.put(livro.getId(), livro);
    }

    public Map<String, Livro> getAcervoLivros() {
        return Map.copyOf(acervoLivros);
    }
}
