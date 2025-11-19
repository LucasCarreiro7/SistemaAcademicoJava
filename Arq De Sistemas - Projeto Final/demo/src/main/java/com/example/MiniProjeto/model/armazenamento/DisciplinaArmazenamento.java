package com.example.MiniProjeto.model.armazenamento;

import java.util.ArrayList;
import java.util.List;

import com.example.MiniProjeto.model.entidade.Disciplina;

public class DisciplinaArmazenamento implements iArmazenamento<Disciplina> {
    public List<Disciplina> listaDisciplinas = new ArrayList<>();

    @Override
    public List<Disciplina> getLista() {
        return listaDisciplinas;
    }
}
