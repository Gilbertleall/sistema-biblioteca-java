package service;

import model.Livro;
import repository.LivroRepository;

import java.util.List;

public class LivroService {

    private LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }


    public void cadastrarLivro(Livro livroNovo) {
        List<Livro> livros = repository.listar();
        for (Livro livro: livros){
            if(livro.getId().equals(livroNovo.getId())){
                System.out.println("Já existe livro com esse ID");
                return;
            }
        }
        repository.salvarLivro(livroNovo);
        System.out.println("Livro salvo com sucesso!");
    }

    public Livro buscarLivroPorId(long id){
        List<Livro> livros = repository.listar();
        for (Livro livro1: livros){
            if(livro1.getId().equals(id)){
                return livro1;
            }
        }
        return null;
    }

    public List<Livro> listarLivros() {
      return repository.listar();
    }

    public void removerLivro (Long id) {
        boolean removido = repository.removerLivro(id);

        if(removido == true){
            System.out.println("livro removido com sucesso!");
        } else {
            System.out.println("livro não encontrado");
        }

        }


        public void atualizarLivro(Long id, String titulo, String autor, int ano){
            boolean livroAtualizar = repository.atualizarLivro(id, titulo, autor, ano);

            if (livroAtualizar == true){
                System.out.println("Livro atualizado com sucesso!");
            } else {
                System.out.println("Livro não encontrado!");
            }



        }
    }




