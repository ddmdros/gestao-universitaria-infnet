package models;

import exceptions.LivroDuplicadoException;
import exceptions.LivroInexistenteException;
import utils.ValidadorIsbn;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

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

    public Optional<Livro> retornaLivroDoAcervoComIsbn(String isbn){
        isbn = ValidadorIsbn.normaliza(isbn);
        for (Livro existente : acervoLivros.values()){
            if(existente.getIsbn().equals(isbn)){
                return Optional.of(existente);
            }
        }
        return Optional.empty();
    }

    public Exemplar adicionaExemplar(String isbn, EstadoConservacao estadoConservacao)
            throws LivroInexistenteException {
        Livro livro = retornaLivroDoAcervoComIsbn(isbn)
                .orElseThrow(() -> new LivroInexistenteException(
                        "O código ISBN informado não corresponde a nenhum livro do acervo."));
        Exemplar exemplar = new Exemplar(livro, estadoConservacao);
        livro.adicionaExemplar(exemplar);
        return exemplar;
    }
}
