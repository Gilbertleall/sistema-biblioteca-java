package main;


import model.Livro;
import repository.LivroRepository;
import service.LivroService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro(1L, "Catapimbas","leonardo de crapio", 2013, true);
        Livro livro2 = new Livro(2L, "carudo","lopes candrio", 2002, true);

        LivroRepository repositorio = new LivroRepository();
        LivroService service = new LivroService(repositorio);


       service.cadastrarLivro(livro1);
       service.cadastrarLivro(livro2);

        service.removerLivro(1L);
        service.atualizarLivro(2L, "sarafrarios", "roberto madeiro", 2018);
        Livro buscar = service.buscarLivroPorId(2L);
        System.out.println(buscar);


        List<Livro> livros = service.listarLivros();
        for (Livro livro: livros){
          System.out.println(livro);
       }









    }

}
