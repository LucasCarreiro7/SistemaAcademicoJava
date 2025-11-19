package com.example.MiniProjeto.model.service.interfaces;

import com.example.MiniProjeto.model.entidade.Aluno;

public interface iGerarMatriculaService {
    String gerarMatricula(Aluno aluno);
    boolean verificarValidade(Aluno aluno);
}
