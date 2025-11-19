package com.example.MiniProjeto.controller.interfaces;

import com.example.MiniProjeto.model.entidade.Aluno;
import com.example.MiniProjeto.model.entidade.Disciplina;

public interface iMatriculaDisciplinaController {
    boolean matricularNaDisciplina(Aluno aluno, Disciplina disciplina);
    boolean cancelar(Aluno aluno, Disciplina disciplina);
}
