package br.edu.poo.m0035.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.github.cdimascio.dotenv.Dotenv;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class RawgService {

    private final String apiKey = Dotenv.load().get("RAWG_API_KEY");

    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public JsonArray buscarJogos(String nome) throws Exception {

        String busca = URLEncoder.encode(
                nome, StandardCharsets.UTF_8
        );

        String url = "https://api.rawg.io/api/games?key="
                + apiKey + "&search=" + busca + "&page_size=5";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(20))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new Exception(
                    "Erro na API: " + response.statusCode()
            );
        }

        JsonObject json = JsonParser.parseString(
                response.body()
        ).getAsJsonObject();

        return json.getAsJsonArray("results");
    }

    public static void main(String[] args) {

        RawgService service = new RawgService();

        try {

            JsonArray jogos = service.buscarJogos("Elden Ring");

            System.out.println("===== JOGOS ENCONTRADOS =====");

            for (int i = 0; i < jogos.size(); i++) {

                JsonObject jogo = jogos.get(i).getAsJsonObject();

                System.out.println(
                        (i + 1) + " - " + jogo.get("name").getAsString()
                );

                System.out.println(
                        "Avaliacao: " + jogo.get("rating").getAsDouble()
                );

                System.out.println("----------------------------");
            }

        } catch (Exception e) {
            System.out.println("Erro ao consultar a API.");
        }
    }
}