package br.edu.poo.m0035.view;

import br.edu.poo.m0035.dao.ColecaoDAO;
import br.edu.poo.m0035.dao.JogoDAO;
import br.edu.poo.m0035.model.Jogo;

import java.sql.SQLException;
import java.util.List;

public class MenuEstatisticas {

    private final JogoDAO jogoDAO = new JogoDAO();
    private final ColecaoDAO colecaoDAO = new ColecaoDAO();

    public void iniciar() {

        try {

            List<Jogo> jogos = jogoDAO.listar();

            int totalColecoes = colecaoDAO.listar().size();
            int totalJogos = jogos.size();

            double totalHoras = 0;
            double somaNotas = 0;

            int jogando = 0;
            int zerados = 0;
            int abandonados = 0;
            int desejados = 0;

            Jogo maisJogado = null;
            Jogo melhorAvaliado = null;

            for (Jogo jogo : jogos) {

                totalHoras += jogo.getHorasJogadas();
                somaNotas += jogo.getNota();

                switch (jogo.getStatus()) {
                    case "JOGANDO" -> jogando++;
                    case "ZERADO" -> zerados++;
                    case "ABANDONADO" -> abandonados++;
                    case "DESEJADO" -> desejados++;
                }

                if (maisJogado == null ||
                        jogo.getHorasJogadas() >
                                maisJogado.getHorasJogadas()) {

                    maisJogado = jogo;
                }

                if (melhorAvaliado == null ||
                        jogo.getNota() >
                                melhorAvaliado.getNota()) {

                    melhorAvaliado = jogo;
                }
            }

            double mediaNotas = totalJogos == 0
                    ? 0 : somaNotas / totalJogos;

            System.out.println("\n====================================");
            System.out.println("      ESTATISTICAS DA BIBLIOTECA");
            System.out.println("====================================");

            System.out.println("Total de colecoes: " + totalColecoes);
            System.out.println("Total de jogos: " + totalJogos);

            System.out.printf("Total de horas jogadas: %.1f h%n",
                    totalHoras);

            System.out.printf("Media das notas: %.2f/10%n",
                    mediaNotas);

            System.out.println("\n--- STATUS DOS JOGOS ---");

            System.out.println("Jogando: " + jogando);
            System.out.println("Zerados: " + zerados);
            System.out.println("Abandonados: " + abandonados);
            System.out.println("Desejados: " + desejados);

            System.out.println("\n--- DESTAQUES ---");

            if (maisJogado != null) {

                System.out.println("Jogo mais jogado: "
                        + maisJogado.getTitulo()
                        + " - "
                        + maisJogado.getHorasJogadas() + " horas");
            }

            if (melhorAvaliado != null) {

                System.out.println("Jogo mais bem avaliado: "
                        + melhorAvaliado.getTitulo()
                        + " - Nota "
                        + melhorAvaliado.getNota());
            }

            if (jogos.isEmpty()) {
                System.out.println("Nenhum jogo cadastrado!");
            }

            System.out.println("====================================");

        } catch (SQLException e) {

            System.out.println("Erro ao gerar estatisticas: "
                    + e.getMessage());
        }
    }
}