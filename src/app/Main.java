package app;

import java.util.Scanner;
import crud.UsuarioCRUD;
import crud.ImovelCRUD;
import crud.LocacaoCRUD;
import crud.AvaliacaoCRUD;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcaoPrincipal = -1;

        while (opcaoPrincipal != 0) {
            System.out.println("\n===== MORAUNI - SISTEMA DE LOCAÇÕES UNIVERSITÁRIAS =====");
            System.out.println("1 - Gerenciar Usuários");
            System.out.println("2 - Gerenciar Imóveis");
            System.out.println("3 - Gerenciar Locações");
            System.out.println("4 - Gerenciar Avaliações");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcaoPrincipal = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcaoPrincipal = -1;
            }

            switch (opcaoPrincipal) {
                case 1 -> UsuarioCRUD.menuUsuario(scanner);
                case 2 -> ImovelCRUD.menuImovel(scanner);
                case 3 -> LocacaoCRUD.menuLocacao(scanner);
                case 4 -> AvaliacaoCRUD.menuAvaliacao(scanner);
                case 0 -> System.out.println("Encerrando o sistema...");
                default -> System.out.println("Opção inválida! Tente novamente.");
            }
        }

        scanner.close();
    }
}
