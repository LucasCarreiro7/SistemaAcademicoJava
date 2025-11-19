package com.example.MiniProjeto.model.factory.concretas;

import java.util.Arrays;
import java.util.List;
import com.example.MiniProjeto.model.entidade.Aluno;
import com.example.MiniProjeto.model.factory.interfaces.iFactory;
import com.google.gson.Gson;

public class AlunoFactory implements iFactory<Aluno> {    
    public List<Aluno> criarLista(String json) {
        if (json == null || json.isEmpty()) {
            return List.of();
        }

        Gson gson = new Gson();
        Aluno[] alunosArray = gson.fromJson(json, Aluno[].class);
        return Arrays.asList(alunosArray);
    }
    
}
