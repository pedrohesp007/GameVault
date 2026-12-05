package br.edu.poo.m0035.service;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class SteamService {

    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    public String buscarPreco(String appId) throws Exception {

        if (appId == null || !appId.matches("\\d+")) {
            return "Indisponivel";
        }

        String url = "https://store.steampowered.com/api/appdetails"
                + "?appids=" + appId
                + "&cc=br&l=brazilian";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", "NextLevel/1.0")
                .header("Accept", "application/json")
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            return "Indisponivel";
        }

        JsonObject json = JsonParser.parseString(response.body())
                .getAsJsonObject();

        JsonObject jogo = json.getAsJsonObject(appId);

        if (jogo == null || !jogo.get("success").getAsBoolean()) {
            return "Indisponivel";
        }

        JsonObject dados = jogo.getAsJsonObject("data");

        if (dados == null) {
            return "Indisponivel";
        }

        if (dados.has("is_free")
                && dados.get("is_free").getAsBoolean()) {
            return "Gratuito";
        }

        if (!dados.has("price_overview")) {
            return "Indisponivel";
        }

        JsonObject preco = dados.getAsJsonObject("price_overview");

        if (!"BRL".equals(preco.get("currency").getAsString())) {
            return "Preco brasileiro indisponivel";
        }

        return preco.get("final_formatted").getAsString();
    }

    public static void main(String[] args) {

        try {

            SteamService service = new SteamService();

            String preco = service.buscarPreco("1245620");

            System.out.println("Jogo: Elden Ring");
            System.out.println("Steam Brasil: " + preco);

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}