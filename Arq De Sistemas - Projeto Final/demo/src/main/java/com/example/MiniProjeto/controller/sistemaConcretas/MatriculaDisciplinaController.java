package com.example.MiniProjeto.controller.sistemaConcretas;

import com.example.MiniProjeto.controller.interfaces.iMatriculaDisciplinaController;
import com.example.MiniProjeto.model.entidade.Aluno;
import com.example.MiniProjeto.model.entidade.Disciplina;
import com.example.MiniProjeto.model.service.interfaces.iSistemaService;
import com.example.MiniProjeto.model.service.sistemaConcretas.MatriculaDisciplinaService;

public class MatriculaDisciplinaController implements iMatriculaDisciplinaController {
    iSistemaService<Aluno, Disciplina> matriculaService = new MatriculaDisciplinaService();

    public boolean matricularNaDisciplina(Aluno aluno, Disciplina disciplina) {
        if (matriculaService.verificarValidade(aluno, disciplina)) {
            matriculaService.processar(aluno, disciplina);
            return true;
        } else {
            return false;
        }
    }

    public boolean cancelar(Aluno aluno, Disciplina disciplina) {
        return matriculaService.cancelar(aluno, disciplina);
    }
}
