package com.example.MiniProjeto.controller.sistemaConcretas;

import com.example.MiniProjeto.controller.interfaces.iGerarMatriculaController;
import com.example.MiniProjeto.model.entidade.Aluno;
import com.example.MiniProjeto.model.service.interfaces.iGerarMatriculaService;
import com.example.MiniProjeto.model.service.sistemaConcretas.GerarMatriculaService;

public class GerarMatriculaController implements iGerarMatriculaController {
    iGerarMatriculaService gerarMatriculaService = new GerarMatriculaService();

    public boolean gerarMatricula(Aluno aluno) {
        if (gerarMatriculaService.verificarValidade(aluno)) {
            gerarMatriculaService.gerarMatricula(aluno);
            return true;
        } else {
            return false;
        }
    }
}
