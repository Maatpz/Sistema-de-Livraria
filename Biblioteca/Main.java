package Biblioteca;

import java.util.Scanner;
import java.time.LocalDate;


public class Main {
public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    Biblioteca biblioteca = new Biblioteca();

    while (true){
    System.out.println("\n");
    System.out.println(              "--------------------- Sistema de Biblioteca ----------------------");

       
    System.out.print("\nDeseja ver os livros disponíveis? (SIM/NÃO): ");
    String resposta = scanner.nextLine();

     if (resposta.equalsIgnoreCase("SIM")) {
        System.out.println("Resposta valida.");
    }else {
        System.out.println("Até logo!");
        break;
    }

  
    biblioteca.listarLivrosDisponiveis();
    System.out.print("\nDigite o ID do livro: ");
    int idLivro = scanner.nextInt();
    scanner.nextLine(); 

    Livro livro = biblioteca.buscarLivroPorId(idLivro);

    if (livro == null) {
        System.out.println("Livro não encontrado");
        continue;
    }

    System.out.print("Digite seu nome: ");
    String nome = scanner.nextLine();

    biblioteca.emprestarLivro(livro, nome);

    System.out.println("\n✅ Empréstimo realizado com sucesso!");
    System.out.println("📖 Livro: " + livro.getTitulo());
    System.out.println("👤 Cliente: " + nome);
    System.out.println("📅 Data de Empréstimo: " + LocalDate.now());
    }
        scanner.close();
    }
}