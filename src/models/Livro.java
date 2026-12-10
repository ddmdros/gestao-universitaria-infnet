package models;

import exceptions.IsbnInvalidoException;
import java.util.ArrayList;
import java.util.List;

import static utils.ValidadorIsbn.*;

public class Livro {
    private String id;
    private String titulo;
    private String autor;
    private String isbn;
    private final List<Exemplar> exemplares = new ArrayList<>();

    private long qtdExemplaresCriados;
    private static long qtdLivrosCriados;

    public Livro(String titulo, String autor, String isbn) throws IsbnInvalidoException {
        if(titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("O título é obrigatório");
        }
        if(autor == null || autor.isBlank()){
            throw new IllegalArgumentException("O autor é obrigatório");
        }
        if(isbn == null || isbn.isBlank()){
            throw new IllegalArgumentException("O ISBN é obrigatório");
        }
        isbn = normaliza(isbn);
        if(!isbnValido(isbn)){
            throw new IsbnInvalidoException("Código ISBN inválido. Forneça um código ISBN no formato ISBN-10 ou ISBN-13.");
        }

        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        qtdLivrosCriados++;
        this.id= "L" + qtdLivrosCriados;
    }

    private static boolean isbnValido(String isbn){
        return switch (isbn.length()) {
            case 10 -> validaIsbn10(isbn);
            case 13 -> validaIsbn13(isbn);
            default -> false;
        };
    }

    public void adicionaExemplar(Exemplar exemplar){
        exemplares.add(exemplar);
    }

    public long geraProximoNumeroExemplar() {
        return ++qtdExemplaresCriados;
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public List<Exemplar> getExemplares() {
        return List.copyOf(exemplares);
    }

    @Override
    public String toString() {
        return "Livro:" +
                "id='" + id + '\'' +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", isbn='" + isbn + '\'' +
                ", qtdExemplaresCriados=" + qtdExemplaresCriados
                ;
    }
}
