package com.example.MiniProjeto.model.armazenamento;

import java.util.ArrayList;
import java.util.List;

import com.example.MiniProjeto.model.entidade.Aluno;


public class AlunosArmazenamento implements iArmazenamento<Aluno> {
    public List<Aluno> listaAlunos = new ArrayList<>();

    public List<Aluno> getLista() {
        return listaAlunos;
    }
   
}