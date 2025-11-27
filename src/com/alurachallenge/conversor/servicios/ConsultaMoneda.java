package com.alurachallenge.conversor.servicios;

import com.alurachallenge.conversor.modelos.Moneda;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaMoneda {
    private static final String api_key = "API-KEY"; // Remplazar aquí
    private static final String base_url = "https://v6.exchangerate-api.com/v6/" + api_key + "/latest/USD";

    public Moneda buscaMoneda() {
        URI direccion = URI.create(base_url);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200 || response.body().contains("\"result\":\"error\"")) {
                throw new RuntimeException("Error en la consulta de la API");
            }
            // mapea la respuesta JSON al Record Moneda
            return new Gson().fromJson(response.body(), Moneda.class);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error de conexión o interrupción: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Error al procesar la respuesta de la API: " + e.getMessage());
        }
    }
}
