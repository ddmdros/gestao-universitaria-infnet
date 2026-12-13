package utils;

import exceptions.IsbnInvalidoException;
import exceptions.LivroDuplicadoException;
import exceptions.LivroInexistenteException;
import models.*;

import java.util.ArrayList;
import java.util.List;

public class GeradorDadosSinteticos {

    public static void populaAcervo(Acervo acervo)
            throws IsbnInvalidoException, LivroDuplicadoException, LivroInexistenteException {
        acervo.adicionaLivro(new Livro("Algoritmos para Iniciantes", "Marina Alves", "9789000000012"));
        acervo.adicionaLivro(new Livro("Banco de Dados na Prática", "Paulo Ferreira", "978-9-0000-0002-9"));
        acervo.adicionaLivro(new Livro("Redes de Computadores Ilustrado", "Helena Duarte", "9789000000036"));
        acervo.adicionaLivro(new Livro("Engenharia de Software Aplicada", "Rafael Mota", "9799000000042"));
        acervo.adicionaLivro(new Livro("Estruturas de Dados em Java", "Luciana Prado", "9000000106"));
        acervo.adicionaLivro(new Livro("Sistemas Operacionais Modernos", "Carlos Neves", "9000000297"));
        acervo.adicionaExemplar("9789000000012", EstadoConservacao.CONSERVADO);
        acervo.adicionaExemplar("9789000000012", EstadoConservacao.CONSERVADO);
        acervo.adicionaExemplar("9789000000012", EstadoConservacao.DANIFICADO);
        acervo.adicionaExemplar("9789000000029", EstadoConservacao.CONSERVADO);
        acervo.adicionaExemplar("9000000106", EstadoConservacao.EM_REPARO);
        acervo.adicionaExemplar("9000000106", EstadoConservacao.APOSENTADO);
    }

    public static void testeCriaUsuarios(){
        Cadastro cadastro = new Cadastro();

        Membro aluno = new Membro("nome do aluno", "matricula do aluno", TipoMembro.ALUNO);
        Membro funcionario = new Membro("nome do funcionario", "matricula do funcionario", TipoMembro.FUNCIONARIO);
        Membro professor = new Membro ("nome do professor", "matricula do professor", TipoMembro.PROFESSOR);
        Administrador admTeste = new Administrador("nome do adm", "matricula do adm");

        List<Usuario> listaUsuarios = new ArrayList<>();
        listaUsuarios.add(aluno);
        listaUsuarios.add(funcionario);
        listaUsuarios.add(professor);
        listaUsuarios.add(admTeste);


        System.out.println("========TESTE FOR EACH COM POLIMORFISMO======");
        for(Usuario usuario : listaUsuarios){
            System.out.println(usuario);
        }

        admTeste.cadastraMembro(cadastro, aluno);
        admTeste.cadastraMembro(cadastro, funcionario);
        admTeste.cadastraMembro(cadastro, professor);

        var cadastroMembros = cadastro.getCadastroMembros();

        System.out.println("==========TESTE FOR EACH IMPLEMENTAÇÃO UC01 passo 3===========");
        for(Membro membro : cadastroMembros.values()){
            System.out.println(membro);
        }
    }

    public static void main(String[] args) {
        testeCriaUsuarios();
    }
}
