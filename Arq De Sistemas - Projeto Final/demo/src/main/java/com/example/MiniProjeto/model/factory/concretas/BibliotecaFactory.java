package com.example.MiniProjeto.model.factory.concretas;

import java.util.Arrays;
import java.util.List;
import com.example.MiniProjeto.model.entidade.Biblioteca;
import com.example.MiniProjeto.model.factory.interfaces.iFactory;
import com.google.gson.Gson;

public class BibliotecaFactory implements iFactory<Biblioteca> {
    public List<Biblioteca> criarLista(String json) {
        if (json == null || json.isEmpty()) {
            return List.of();
        }

        Gson gson = new Gson();
        Biblioteca[] bibliotecaArray = gson.fromJson(json, Biblioteca[].class);
        return Arrays.asList(bibliotecaArray);
    }

}
