package models;

import exceptions.LivroDuplicadoException;
import java.util.HashMap;
import java.util.Map;

public class Acervo {
    private final Map<String, Livro> acervoLivros = new HashMap<>();

    public void adicionaLivro(Livro livro) throws LivroDuplicadoException {
        for (Livro existente : acervoLivros.values()) {
            if (existente.getIsbn().equals(livro.getIsbn())) {
                throw new LivroDuplicadoException("O livro que você está tentando cadastrar já está cadastrado no acervo.");
            }
        }
         acervoLivros.put(livro.getId(), livro);
    }

    public Map<String, Livro> getAcervoLivros() {
        return Map.copyOf(acervoLivros);
    }
}
