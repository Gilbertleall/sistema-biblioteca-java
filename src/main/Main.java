package main;


import model.Livro;
import repository.LivroRepository;
import service.LivroService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LivroRepository repositorio = new LivroRepository();
        LivroService service = new LivroService(repositorio);

        int opcao = -1;
        Scanner entrada = new Scanner(System.in);


        while (opcao != 0) {
            System.out.println("\n===== SISTEMA BIBLIOTECA =====");
            System.out.println("1- Cadastrar livro");
            System.out.println("2- Listar livros");
            System.out.println("3- Buscar livro");
            System.out.println("4- Atualizar livro");
            System.out.println("5- Remover livro");
            System.out.println("0- Sair");
            opcao = entrada.nextInt();


        switch (opcao) {
            case 1:
                System.out.println("Qual o ID do produto? /EM LONG/");
                Long id = entrada.nextLong();
                entrada.nextLine();
                System.out.println("Qual o titulo do livro ?");
                String novTitulo = entrada.nextLine();
                System.out.println("Qual o nome do autor ?");
                String novAutor = entrada.nextLine();
                System.out.println("Qual o ano do livro ?");
                int novAno = entrada.nextInt();
                boolean disponivel = true;
                Livro livro = new Livro(id,novTitulo,novAutor,novAno,disponivel);
                service.cadastrarLivro(livro);
                break;
            case 2:
                for (Livro livro1: service.listarLivros()){
                    System.out.println(livro1);
                }
                break;
            case 3:
                System.out.println("Qual o ID do livro? ");
                long opc = entrada.nextLong();
                Livro livro1 = service.buscarLivroPorId(opc);
                if (livro1 != null){
                    System.out.println(livro1);
                }else {
                    System.out.println("Livro não encontrado");
                }
                break;
            case 4:
                System.out.println("Digite ID do livro que mudará");
                Long newID = entrada.nextLong();
                entrada.nextLine();
                System.out.println("Qual o novo Titulo do livro?");
                String newTitulo = entrada.nextLine();
                System.out.println("Qual o nome do autor ? ");
                String newNome = entrada.nextLine();
                System.out.println("Qual o ano do livro ?");
                int newAno = entrada.nextInt();
                boolean newDisponivel = true;
                service.atualizarLivro(newID,newTitulo,newNome,newAno);
                break;
            case 5:
                System.out.println("Qual o ID do livro que quer remover? ");
                Long novId = entrada.nextLong();
                service.removerLivro(novId);
                break;
            default:
                System.out.println("Saindo...");

        }

    }




    }
}