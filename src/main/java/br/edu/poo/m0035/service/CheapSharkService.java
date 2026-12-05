package br.edu.poo.m0035.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class CheapSharkService {

    private static final String BASE_URL =
            "https://www.cheapshark.com/api/1.0/games";

    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public JsonArray buscarJogos(String nome) throws Exception {

        String titulo = URLEncoder.encode(
                nome, StandardCharsets.UTF_8
        );

        String url = BASE_URL + "?title=" + titulo + "&limit=10";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", "NextLevel/1.0")
                .header("Accept", "application/json")
                .timeout(Duration.ofSeconds(15))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new Exception(
                    "Erro na API. Codigo: " + response.statusCode()
            );
        }

        return JsonParser.parseString(response.body())
                .getAsJsonArray();
    }

    public static void main(String[] args) {

        try {
            CheapSharkService service = new CheapSharkService();

            JsonArray jogos = service.buscarJogos("GTA");

            System.out.println(jogos);

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}