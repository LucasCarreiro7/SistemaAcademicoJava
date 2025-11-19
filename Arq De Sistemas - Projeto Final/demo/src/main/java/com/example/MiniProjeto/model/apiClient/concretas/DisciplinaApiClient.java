package com.example.MiniProjeto.model.apiClient.concretas;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.example.MiniProjeto.model.apiClient.interfaces.iApiClient;

public class DisciplinaApiClient implements iApiClient {
        private final String endpoint = "https://sswfuybfs8.execute-api.us-east-2.amazonaws.com/disciplinaServico/msDisciplina";

        public String buscarJson() {
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endpoint))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return response.body(); 

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
