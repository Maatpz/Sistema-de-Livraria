package Biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class Biblioteca {

    private List<Livro> livros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();


    public Biblioteca() {
        carregarDados();
    }

    private void carregarDados() {
        
        Autor autor1 = new Autor(1, "Machado de Assis", "1839-06-21");
        Autor autor2 = new Autor(2, "George Orwell", "1903-06-25");

        autores.add(autor1);
        autores.add(autor2);

        livros.add(new Livro(1, "Dom Casmurro", autor1, true, "2024-01-10", "2024-01-10"));
        livros.add(new Livro(2, "1984", autor1, true, "2024-01-10", "2024-01-10"));
        livros.add(new Livro(3, "Memórias Póstumas", autor2, true, "2024-01-10", "2024-01-10"));
        livros.add(new Livro(4, "A Revolução dos Bichos", autor2, true, "2024-01-10", "2024-01-10"));
    }


    public void listarLivrosDisponiveis() {
        System.out.println("\n📚 Livros disponíveis:");

        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                System.out.println(
                    livro.getId() + " - " + livro.getTitulo() +
                    " | Autor: " + livro.getAutor().getNome()
                );
            }
        }
    }

    public Livro buscarLivroPorId(int id) {
        for (Livro livro : livros) {
            if (livro.getId() == id && livro.isDisponivel()) {
                return livro;
            }
        }
        return null;
    }

    public void emprestarLivro(Livro livro, String nomeCliente) {
        livro.setDisponivel(false);
        Emprestimo e = new Emprestimo(
                emprestimos.size() + 1,
                livro,
                nomeCliente,
                LocalDate.now().toString(),
                null
            
        );
        emprestimos.add(e);
    }
}
