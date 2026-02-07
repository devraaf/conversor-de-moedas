package devraaf.conversor.moedas.service;

import com.google.gson.Gson;
import devraaf.conversor.moedas.model.FiltroMoedas;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConversorDeMoedas {
    String apiKey = "993ce6727e2a0ed8fef5948c";

    public FiltroMoedas buscaCotacao(String moedaBase) throws IOException, InterruptedException {

        String url = "https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/" + moedaBase;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());


        Gson gson = new Gson();
        return gson.fromJson(response.body(), FiltroMoedas.class);

    }
}
