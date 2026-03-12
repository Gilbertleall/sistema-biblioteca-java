package repository;

import model.Livro;

import java.util.ArrayList;
import java.util.List;

public class LivroRepository {

    private List<Livro> livros = new ArrayList<>();

    public void salvarLivro (Livro livro){

        livros.add(livro);
    }

    public List<Livro> listar () {
        return new ArrayList<>(livros);
    }

    public boolean removerLivro (Long newID){
        return livros.removeIf(livro -> livro.getId().equals(newID));

    }

    public boolean atualizarLivro(Long newId,String newTitulo, String newAutor, int newAno){

        for(Livro livro: livros){
            if (livro.getId().equals(newId)){
                livro.setTitulo(newTitulo);
                livro.setAutor(newAutor);
                livro.setAno(newAno);

                return true;
            }
        }
        return false;
    }



}
