package br.edu.poo.m0035.view;

import br.edu.poo.m0035.service.RawgService;
import br.edu.poo.m0035.util.Entrada;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

public class MenuAPI {

    public void iniciar() {

        RawgService service = new RawgService();

        System.out.println("\n====================================");
        System.out.println("       BUSCAR JOGOS NA RAWG");
        System.out.println("====================================");

        String nome = Entrada.lerTexto("Digite o nome do jogo: ");

        try {

            JsonArray jogos = service.buscarJogos(nome);

            if (jogos.isEmpty()) {
                System.out.println("Nenhum jogo encontrado!");
                return;
            }

            System.out.println("\n--- JOGOS ENCONTRADOS ---");

            for (int i = 0; i < jogos.size(); i++) {

                JsonObject jogo = jogos.get(i).getAsJsonObject();

                System.out.println("\n" + (i + 1) + " - "
                        + jogo.get("name").getAsString());

                System.out.println("Avaliacao: "
                        + jogo.get("rating").getAsDouble() + "/5");

                if (jogo.has("released")
                        && !jogo.get("released").isJsonNull()) {

                    System.out.println("Lancamento: "
                            + jogo.get("released").getAsString());
                }

                System.out.println("----------------------------");
            }

            System.out.println("\n0 - Voltar");

            int opcao = Entrada.lerInteiro(
                    "Escolha um jogo para importar: "
            );

            if (opcao == 0) {
                return;
            }

            if (opcao < 1 || opcao > jogos.size()) {
                System.out.println("Opcao invalida!");
                return;
            }

            JsonObject selecionado = jogos.get(opcao - 1)
                    .getAsJsonObject();

            String titulo = selecionado.get("name").getAsString();

            String genero = "Nao informado";
            String plataforma = "Nao informada";

            if (selecionado.has("genres")
                    && selecionado.get("genres").isJsonArray()) {

                JsonArray generos = selecionado.getAsJsonArray("genres");

                if (!generos.isEmpty()) {
                    genero = generos.get(0)
                            .getAsJsonObject()
                            .get("name").getAsString();
                }
            }

            if (selecionado.has("platforms")
                    && selecionado.get("platforms").isJsonArray()) {

                JsonArray plataformas =
                        selecionado.getAsJsonArray("platforms");

                if (!plataformas.isEmpty()) {
                    plataforma = plataformas.get(0)
                            .getAsJsonObject()
                            .getAsJsonObject("platform")
                            .get("name").getAsString();
                }
            }

            MenuJogo menuJogo = new MenuJogo();

            menuJogo.importarJogo(titulo, genero, plataforma);

        } catch (Exception e) {
            System.out.println("Erro ao buscar ou importar jogo.");
        }
    }
}