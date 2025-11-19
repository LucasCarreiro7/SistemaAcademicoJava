package com.example.MiniProjeto.model.service.sistemaConcretas;

import com.example.MiniProjeto.model.entidade.Aluno;
import com.example.MiniProjeto.model.entidade.Disciplina;
import com.example.MiniProjeto.model.service.interfaces.iSistemaService;

public class MatriculaDisciplinaService implements iSistemaService<Aluno, Disciplina> {
    public boolean verificarValidade(Aluno aluno, Disciplina disciplina) {
        if (aluno.getStatus().equals("Trancado") || aluno.getStatus().equals("Cancelado") || aluno.getStatus().equalsIgnoreCase("Concluído") || !aluno.getCurso().equals(disciplina.getCurso()) || aluno.getContDisciplinas() >= 5 || disciplina.getVagas() == 0 ) {
            return false;
        } else {
            return true;
        }      
    }

    public void processar(Aluno aluno, Disciplina disciplina) {
        aluno.setContDisciplinas(aluno.getContDisciplinas() + 1);
        aluno.getDisciplinasEmCurso().add(disciplina);
        disciplina.setAlunosMatriculados(disciplina.getAlunosMatriculados() + 1);
        disciplina.setVagas(disciplina.getVagas() - 1);
    }

    public boolean cancelar(Aluno aluno, Disciplina disciplina) {
        if (!aluno.getDisciplinasEmCurso().contains(disciplina)) {
            return false;
        } else {
            aluno.getDisciplinasEmCurso().remove(disciplina);
            aluno.setContDisciplinas(aluno.getContDisciplinas() - 1);
            disciplina.setAlunosMatriculados(disciplina.getAlunosMatriculados() - 1);
            disciplina.setVagas(disciplina.getVagas() + 1);
            return true;
        }
    }
}
