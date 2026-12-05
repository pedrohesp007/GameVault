package br.edu.poo.m0035.service;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class CotacaoService {

    private static final String URL =
            "https://api.frankfurter.dev/v2/rate/usd/brl";

    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    public double buscarCotacao() throws Exception {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL))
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
            throw new Exception("Cotacao indisponivel.");
        }

        JsonObject json = JsonParser.parseString(response.body())
                .getAsJsonObject();

        return json.get("rate").getAsDouble();
    }

    public static void main(String[] args) {

        try {

            CotacaoService service = new CotacaoService();

            double cotacao = service.buscarCotacao();

            System.out.printf("1 dolar = R$ %.2f%n", cotacao);

            System.out.printf(
                    "US$ 50 = R$ %.2f%n", 50 * cotacao
            );

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}