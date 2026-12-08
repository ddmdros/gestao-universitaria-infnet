package models;

public class Livro {
    private String id;
    private String titulo;
    private String autor;
    private String isbn;

    private static long qtdLivrosCriados;

    public Livro(String titulo, String autor, String isbn){
        if(titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("O título é obrigatório");
        }
        if(autor == null || autor.isBlank()){
            throw new IllegalArgumentException("O autor é obrigatório");
        }
        if(isbn == null || isbn.isBlank()){
            throw new IllegalArgumentException("O ISBN é obrigatório");
        }
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        qtdLivrosCriados++;
        this.id= "L" + qtdLivrosCriados;
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    @Override
    public String toString() {
        return "Livro{" +
                "id='" + id + '\'' +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", isbn='" + isbn + '\'' +
                '}';
    }
}
