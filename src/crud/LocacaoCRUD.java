package crud;

import dao.LocacaoDAO;
import entidades.Locacao;
import java.util.List;
import java.util.Scanner;

public class LocacaoCRUD {
    private static final LocacaoDAO locacaoDAO = new LocacaoDAO();

    public static void menuLocacao(Scanner scanner) {
        int opcao;
        do {
            System.out.println("\n=== MENU LOCAÇÕES ===");
            System.out.println("1 - Inserir locação");
            System.out.println("2 - Listar locações");
            System.out.println("3 - Atualizar locação");
            System.out.println("4 - Excluir locação");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> inserir(scanner);
                case 2 -> listar();
                case 3 -> atualizar(scanner);
                case 4 -> excluir(scanner);
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private static void inserir(Scanner scanner) {
        Locacao locacao = new Locacao();

        System.out.print("ID do imóvel: ");
        locacao.setIdImovel(scanner.nextInt());
        scanner.nextLine();
        System.out.print("ID do usuário: ");
        locacao.setIdUsuario(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Data início (AAAA-MM-DD): ");
        locacao.setDataInicio(java.sql.Date.valueOf(scanner.nextLine()));
        System.out.print("Data fim (AAAA-MM-DD): ");
        locacao.setDataFim(java.sql.Date.valueOf(scanner.nextLine()));

        locacaoDAO.inserirLocacao(locacao);
    }

    private static void listar() {
        List<Locacao> lista = locacaoDAO.listarLocacoes();
        System.out.println("\n--- LISTA DE LOCAÇÕES ---");
        for (Locacao l : lista) {
            System.out.println("ID: " + l.getId() +
                    " | Imóvel: " + l.getIdImovel() +
                    " | Usuário: " + l.getIdUsuario() +
                    " | Início: " + l.getDataInicio() +
                    " | Fim: " + l.getDataFim());
        }
    }

    private static void atualizar(Scanner scanner) {
        Locacao locacao = new Locacao();
        System.out.print("Informe o ID da locação a atualizar: ");
        locacao.setId(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Nova data início (AAAA-MM-DD): ");
        locacao.setDataInicio(java.sql.Date.valueOf(scanner.nextLine()));
        System.out.print("Nova data fim (AAAA-MM-DD): ");
        locacao.setDataFim(java.sql.Date.valueOf(scanner.nextLine()));

        locacaoDAO.atualizarLocacao(locacao);
    }

    private static void excluir(Scanner scanner) {
        System.out.print("Informe o ID da locação a excluir: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        locacaoDAO.excluirLocacao(id);
    }
}
