package crud;

import dao.UsuarioDAO;
import entidades.Usuario;
import java.sql.Timestamp;
import java.util.List;
import java.util.Scanner;

public class UsuarioCRUD {
    private static final UsuarioDAO dao = new UsuarioDAO();

    public static void menuUsuario(Scanner scanner) {
        int opcao;
        do {
            System.out.println("\n===== MENU USUÁRIOS =====");
            System.out.println("1 - Inserir usuário");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Atualizar usuário");
            System.out.println("4 - Excluir usuário");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> inserir(scanner);
                case 2 -> listar();
                case 3 -> atualizar(scanner);
                case 4 -> excluir(scanner);
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private static void inserir(Scanner scanner) {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        System.out.print("Tipo (estudante/proprietario): ");
        String tipo = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        Usuario usuario = new Usuario(0, nome, email, senha, tipo, telefone, new Timestamp(System.currentTimeMillis()));
        dao.inserirUsuario(usuario);
    }

    private static void listar() {
        List<Usuario> lista = dao.listarUsuarios();
        System.out.println("\n--- LISTA DE USUÁRIOS ---");
        for (Usuario u : lista) {
            System.out.println(u.getId() + " | " + u.getNome() + " | " + u.getEmail() + " | " + u.getTipo());
        }
    }

    private static void atualizar(Scanner scanner) {
        System.out.print("Informe o ID do usuário a atualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Novo nome: ");
        String nome = scanner.nextLine();
        System.out.print("Novo email: ");
        String email = scanner.nextLine();
        System.out.print("Nova senha: ");
        String senha = scanner.nextLine();
        System.out.print("Novo tipo: ");
        String tipo = scanner.nextLine();
        System.out.print("Novo telefone: ");
        String telefone = scanner.nextLine();

        Usuario usuario = new Usuario(id, nome, email, senha, tipo, telefone, new Timestamp(System.currentTimeMillis()));
        dao.atualizarUsuario(usuario);
    }

    private static void excluir(Scanner scanner) {
        System.out.print("Informe o ID do usuário a excluir: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        dao.excluirUsuario(id);
    }
}
