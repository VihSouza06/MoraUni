package crud;

import dao.ImovelDAO;
import entidades.Imovel;
import java.util.List;
import java.util.Scanner;

public class ImovelCRUD {
    private static final ImovelDAO imovelDAO = new ImovelDAO();

    public static void menuImovel(Scanner scanner) {
        int opcao;
        do {
            System.out.println("\n=== MENU IMÓVEIS ===");
            System.out.println("1 - Inserir imóvel");
            System.out.println("2 - Listar imóveis");
            System.out.println("3 - Atualizar imóvel");
            System.out.println("4 - Excluir imóvel");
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
        Imovel imovel = new Imovel();

        System.out.print("ID do proprietário: ");
        imovel.setIdProprietario(Integer.parseInt(scanner.nextLine()));
        System.out.print("Título do imóvel: ");
        imovel.setTitulo(scanner.nextLine());
        System.out.print("Descrição: ");
        imovel.setDescricao(scanner.nextLine());
        System.out.print("Endereço: ");
        imovel.setEndereco(scanner.nextLine());
        System.out.print("Cidade: ");
        imovel.setCidade(scanner.nextLine());
        System.out.print("Estado: ");
        imovel.setEstado(scanner.nextLine());
        System.out.print("Preço mensal: ");
        imovel.setPrecoMensal(Double.parseDouble(scanner.nextLine()));
        System.out.print("Número de vagas/quartos: ");
        imovel.setVagasQuarto(Integer.parseInt(scanner.nextLine()));

        imovel.setDisponivel(true);

        imovelDAO.inserirImovel(imovel);
    }

    private static void listar() {
        List<Imovel> lista = imovelDAO.listarImoveis();
        System.out.println("\n--- LISTA DE IMÓVEIS ---");
        for (Imovel i : lista) {
            System.out.println("ID: " + i.getId() +
                    " | Proprietário: " + i.getIdProprietario() +
                    " | Endereço: " + i.getEndereco() +
                    " | Preço: R$" + i.getPrecoMensal() +
                    " | Disponível: " + i.isDisponivel());
        }
    }

    private static void atualizar(Scanner scanner) {
        Imovel imovel = new Imovel();
        System.out.print("Informe o ID do imóvel a atualizar: ");
        imovel.setId(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Novo endereço: ");
        imovel.setEndereco(scanner.nextLine());
        System.out.print("Novo preço mensal: ");
        imovel.setPrecoMensal(scanner.nextDouble());
        scanner.nextLine();

        System.out.print("Nova descrição: ");
        imovel.setDescricao(scanner.nextLine());
        System.out.print("Está disponível? (true/false): ");
        imovel.setDisponivel(scanner.nextBoolean());
        scanner.nextLine();

        imovelDAO.atualizarImovel(imovel);
    }

    private static void excluir(Scanner scanner) {
        System.out.print("Informe o ID do imóvel a excluir: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        imovelDAO.excluirImovel(id);
    }
}
