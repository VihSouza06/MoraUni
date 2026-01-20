package crud;

import dao.AvaliacaoDAO;
import entidades.Avaliacao;
import java.util.List;
import java.util.Scanner;

public class AvaliacaoCRUD {
    private static final AvaliacaoDAO avaliacaoDAO = new AvaliacaoDAO();

    public static void menuAvaliacao(Scanner scanner) {
        int opcao;
        do {
            System.out.println("\n=== MENU AVALIAÇÕES ===");
            System.out.println("1 - Inserir avaliação");
            System.out.println("2 - Listar avaliações");
            System.out.println("3 - Atualizar avaliação");
            System.out.println("4 - Excluir avaliação");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = Integer.parseInt(scanner.nextLine());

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
        Avaliacao avaliacao = new Avaliacao();
        System.out.print("ID do usuário: ");
        avaliacao.setIdUsuario(Integer.parseInt(scanner.nextLine()));
        System.out.print("ID do imóvel: ");
        avaliacao.setIdImovel(Integer.parseInt(scanner.nextLine()));
        System.out.print("Nota (0 a 5): ");
        avaliacao.setNota(Integer.parseInt(scanner.nextLine()));
        System.out.print("Comentário: ");
        avaliacao.setComentario(scanner.nextLine());

        avaliacaoDAO.inserirAvaliacao(avaliacao);
    }

    private static void listar() {
        List<Avaliacao> lista = avaliacaoDAO.listarAvaliacoes();
        System.out.println("\n--- LISTA DE AVALIAÇÕES ---");
        for (Avaliacao a : lista) {
            System.out.println("ID: " + a.getId() +
                    " | Usuário: " + a.getIdUsuario() +
                    " | Imóvel: " + a.getIdImovel() +
                    " | Nota: " + a.getNota() +
                    " | Comentário: " + a.getComentario() +
                    " | Data: " + a.getDataAvaliacao());
        }
    }

    private static void atualizar(Scanner scanner) {
        Avaliacao avaliacao = new Avaliacao();
        System.out.print("ID da avaliação: ");
        avaliacao.setId(Integer.parseInt(scanner.nextLine()));
        System.out.print("Nova nota: ");
        avaliacao.setNota(Integer.parseInt(scanner.nextLine()));
        System.out.print("Novo comentário: ");
        avaliacao.setComentario(scanner.nextLine());

        avaliacaoDAO.atualizarAvaliacao(avaliacao);
    }

    private static void excluir(Scanner scanner) {
        System.out.print("ID da avaliação a excluir: ");
        int id = Integer.parseInt(scanner.nextLine());
        avaliacaoDAO.excluirAvaliacao(id);
    }
}
