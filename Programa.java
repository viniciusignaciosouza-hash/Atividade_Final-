import java.util.Scanner;
import java.time.LocalDate;
import java.util.ArrayList;
import model.Livro;
import model.Emprestimo;
import model.Usuario;

public class Programa {
    static ArrayList<Usuario> usuarios = new ArrayList<>();
    static ArrayList<Livro> livros = new ArrayList<>();
    static ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 6) {
            System.out.println("\n=== SISTEMA DE BIBLIOTECA ===");
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Cadastrar Usuário");
            System.out.println("3. Realizar Empréstimo");
            System.out.println("4. Devolver Livro");
            System.out.println("5. Listar Livros");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); 

            if (opcao == 1) {
                System.out.println("\n--- CADASTRAR LIVRO ---");
                System.out.print("Título: ");
                String titulo = scanner.nextLine();

                System.out.print("Autor: ");
                String autor = scanner.nextLine();

                System.out.print("ISBN: ");
                String isbn = scanner.nextLine();

                System.out.print("Quantidade: ");
                int quantidadeDisponivel = scanner.nextInt();
                scanner.nextLine();

                livros.add(new Livro(titulo, autor, isbn, quantidadeDisponivel));
                System.out.println("Livro cadastrado com sucesso!!!");

            } else if (opcao == 2) {
                System.out.println("\n--- CADASTRAR USUÁRIO ---");
                System.out.print("Nome: ");
                String nome = scanner.nextLine();

                System.out.print("Matrícula: ");
                String matricula = scanner.nextLine();

                System.out.print("E-mail: ");
                String email = scanner.nextLine();

                usuarios.add(new Usuario(nome, matricula, email));
                System.out.println("Usuário cadastrado com sucesso!!!");

            } else if (opcao == 3) {
                if (usuarios.isEmpty() || livros.isEmpty()) {
                    System.out.println("Cadastre pelo menos 1 usuário e 1 livro antes!");
                    continue;
                }

                mostrarUsuarios();
                System.out.print("Digite o número do usuário: ");
                int numeroUsuario = scanner.nextInt();
                scanner.nextLine();

                if (numeroUsuario < 0 || numeroUsuario >= usuarios.size()) {
                    System.out.println("Usuário inválido!");
                    continue;
                }
                Usuario usuarioEscolhido = usuarios.get(numeroUsuario);

                mostrarLivros();
                System.out.print("Digite o número do livro: ");
                int numeroLivro = scanner.nextInt();
                scanner.nextLine();

                if (numeroLivro < 0 || numeroLivro >= livros.size()) {
                    System.out.println("Livro inválido!");
                    continue;
                }
                Livro livroEscolhido = livros.get(numeroLivro);

                if (livroEscolhido.getQuantidadeDisponivel() == 0) {
                    System.out.println("Esse livro está esgotado!");
                    continue;
                }

                LocalDate hoje = LocalDate.now();
                LocalDate devolucao = hoje.plusDays(7);

                emprestimos.add(new Emprestimo(usuarioEscolhido, livroEscolhido, hoje, devolucao));
                livroEscolhido.setQuantidadeDisponivel(livroEscolhido.getQuantidadeDisponivel() - 1);

                System.out.println("Empréstimo feito! Devolver até: " + devolucao);

            } else if (opcao == 4) {
                if (emprestimos.isEmpty()) {
                    System.out.println("Nenhum empréstimo registrado!");
                    continue;
                }

                mostrarEmprestimos();
                System.out.print("Digite o número do empréstimo para devolver: ");
                int numeroEmprestimo = scanner.nextInt();
                scanner.nextLine();

                if (numeroEmprestimo < 0 || numeroEmprestimo >= emprestimos.size()) {
                    System.out.println("Empréstimo inválido!");
                    continue;
                }
                Emprestimo emprestimoEscolhido = emprestimos.get(numeroEmprestimo);

                if (emprestimoEscolhido.getDataDevolucaoReal() != null) {
                    System.out.println("Esse livro já foi devolvido!");
                    continue;
                }

                emprestimoEscolhido.setDataDevolucaoReal(LocalDate.now());
                Livro livroDevolvido = emprestimoEscolhido.getLivro();
                livroDevolvido.setQuantidadeDisponivel(livroDevolvido.getQuantidadeDisponivel() + 1);

                System.out.println("Livro devolvido com sucesso!");

            } else if (opcao == 5) {
                mostrarLivros();

            } else if (opcao == 6) {
                System.out.println("Encerrando o sistema...");

            } else {
                System.out.println("Opção inválida! Tente novamente.");
            }
        }
        scanner.close();
    }

    public static void mostrarUsuarios() {
        System.out.println("\n--- USUÁRIOS ---");
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println(i + " - " + usuarios.get(i).getNome() + " (Matrícula: " + usuarios.get(i).getMatricula() + ")");
        }
    }

    public static void mostrarLivros() {
        System.out.println("\n--- LIVROS ---");
        for (int i = 0; i < livros.size(); i++) {
            Livro livro = livros.get(i);
            System.out.println(i + " - " + livro.getTitulo() + " | Autor: " + livro.getAutor() + " | Disponíveis: " + livro.getQuantidadeDisponivel());
        }
    }

    public static void mostrarEmprestimos() {
        System.out.println("\n--- EMPRÉSTIMOS EM ABERTO ---");
        for (int i = 0; i < emprestimos.size(); i++) {
            Emprestimo emp = emprestimos.get(i);
            if (emp.getDataDevolucaoReal() == null) {
                System.out.println(i + " - Livro: " + emp.getLivro().getTitulo() + " | Usuário: " + emp.getUsuario().getNome());
            }
        }
    }
}