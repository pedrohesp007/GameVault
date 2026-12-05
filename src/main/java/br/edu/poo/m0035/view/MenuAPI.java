package br.edu.poo.m0035.view;

import br.edu.poo.m0035.service.CheapSharkService;
import br.edu.poo.m0035.service.CotacaoService;
import br.edu.poo.m0035.service.SteamService;
import br.edu.poo.m0035.util.Entrada;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

public class MenuAPI {

    public void iniciar() {

        CheapSharkService service = new CheapSharkService();
        CotacaoService cotacaoService = new CotacaoService();
        SteamService steamService = new SteamService();

        System.out.println("\n====================================");
        System.out.println("     CONSULTA DE JOGOS - NEXTLEVEL");
        System.out.println("====================================");

        String nome = Entrada.lerTexto("Digite o nome do jogo: ");

        if (nome.isBlank()) {
            System.out.println("Informe um nome valido!");
            return;
        }

        try {

            JsonArray jogos = service.buscarJogos(nome);

            if (jogos.isEmpty()) {
                System.out.println("Nenhum jogo encontrado!");
                return;
            }

            double cotacao = 0;

            try {
                cotacao = cotacaoService.buscarCotacao();

                System.out.printf(
                        "%nCotacao: US$ 1 = R$ %.2f%n", cotacao
                );

            } catch (Exception e) {
                System.out.println("Cotacao indisponivel.");
            }

            System.out.println("\n--- JOGOS ENCONTRADOS ---");

            for (int i = 0; i < jogos.size(); i++) {

                JsonObject jogo = jogos.get(i).getAsJsonObject();

                double preco = jogo.get("cheapest").getAsDouble();

                System.out.println("\n" + (i + 1) + " - "
                        + jogo.get("external").getAsString());

                System.out.printf(
                        "Preco internacional: US$ %.2f%n", preco
                );

                if (cotacao > 0) {
                    System.out.printf(
                            "Conversao estimada: R$ %.2f%n",
                            preco * cotacao
                    );
                }

                System.out.println("----------------------------");
            }

            System.out.println("\n0 - Voltar");

            int opcao = Entrada.lerInteiro(
                    "Escolha um jogo para consultar: "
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

            String titulo = selecionado.get("external").getAsString();
            double preco = selecionado.get("cheapest").getAsDouble();

            System.out.println("\n===== COMPARACAO DE PRECOS =====");
            System.out.println("Jogo: " + titulo);

            System.out.printf(
                    "Preco internacional: US$ %.2f%n", preco
            );

            if (cotacao > 0) {
                System.out.printf(
                        "Conversao estimada: R$ %.2f%n",
                        preco * cotacao
                );
            }

            String appId = "";

            if (selecionado.has("steamAppID")
                    && !selecionado.get("steamAppID").isJsonNull()) {

                appId = selecionado.get("steamAppID").getAsString();
            }

            try {

                String precoSteam = steamService.buscarPreco(appId);

                System.out.println("Steam Brasil: " + precoSteam);

            } catch (Exception e) {
                System.out.println("Steam Brasil: Indisponivel");
            }

            System.out.println("================================");

            System.out.println("\n1 - Importar para minha biblioteca");
            System.out.println("0 - Voltar");

            int importar = Entrada.lerInteiro("Escolha uma opcao: ");

            if (importar == 0) {
                return;
            }

            if (importar != 1) {
                System.out.println("Opcao invalida!");
                return;
            }

            String genero = Entrada.lerTexto(
                    "Informe o genero do jogo: "
            );

            String plataforma = Entrada.lerTexto(
                    "Informe a plataforma do jogo: "
            );

            MenuJogo menuJogo = new MenuJogo();

            menuJogo.importarJogo(titulo, genero, plataforma);

        } catch (Exception e) {
            System.out.println("Erro ao buscar ou importar jogo.");
            System.out.println("Detalhes: " + e.getMessage());
        }
    }
}