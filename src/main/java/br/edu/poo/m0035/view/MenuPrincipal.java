package br.edu.poo.m0035.view;

import br.edu.poo.m0035.util.Entrada;

public class MenuPrincipal {

    public void iniciar() {

        int opcao;

        do {

            System.out.println("\n========================================");
            System.out.println("              NEXTLEVEL");
            System.out.println("     Sua jornada gamer comeca aqui");
            System.out.println("========================================");
            System.out.println("1 - Gerenciar colecoes");
            System.out.println("2 - Gerenciar minha biblioteca");
            System.out.println("3 - Pesquisar jogos e comparar precos");
            System.out.println("4 - Estatisticas de desempenho");
            System.out.println("0 - Sair");
            System.out.println("========================================");

            opcao = Entrada.lerInteiro("Escolha uma opcao: ");

            switch (opcao) {

                case 1 -> new MenuColecao().iniciar();

                case 2 -> new MenuJogo().iniciar();

                case 3 -> new MenuAPI().iniciar();

                case 4 -> new MenuEstatisticas().iniciar();

                case 0 -> System.out.println(
                        "Obrigado por usar o NextLevel! Ate a proxima!"
                );

                default -> System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }
}