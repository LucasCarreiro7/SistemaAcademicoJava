package com.example.MiniProjeto.model.factory.concretas;

import java.util.Arrays;
import java.util.List;
import com.example.MiniProjeto.model.entidade.Disciplina;
import com.example.MiniProjeto.model.factory.interfaces.iFactory;
import com.google.gson.Gson;

public class DisciplinaFactory implements iFactory<Disciplina> {
    public List<Disciplina> criarLista(String json) {
        if (json == null || json.isEmpty()) {
            return List.of();
        }

        Gson gson = new Gson();
        Disciplina[] disciplinasArray = gson.fromJson(json, Disciplina[].class);
        return Arrays.asList(disciplinasArray);
    }
}
