package com.example.MiniProjeto.model.apiClient.concretas;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.example.MiniProjeto.model.apiClient.interfaces.iApiClient;

public class AlunoApiClient implements iApiClient {
    private final String endpoint = "https://rmi6vdpsq8.execute-api.us-east-2.amazonaws.com/msAluno";

        public String buscarJson() {
        try {
            HttpClient cliente = HttpClient.newHttpClient();
            HttpRequest requisicao = HttpRequest.newBuilder()
                    .uri(URI.create(endpoint))
                    .GET()
                    .build();

            HttpResponse<String> resposta = cliente.send(requisicao, HttpResponse.BodyHandlers.ofString());
            return resposta.body(); 

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
