package com.example.MiniProjeto.model.service.sistemaConcretas;

import java.time.LocalDate;
import java.util.Random;

import com.example.MiniProjeto.model.entidade.Aluno;
import com.example.MiniProjeto.model.service.interfaces.iGerarMatriculaService;

public class GerarMatriculaService implements iGerarMatriculaService{
    public String gerarMatricula(Aluno aluno) {
        LocalDate dataAtual = LocalDate.now();
        int ano = dataAtual.getYear();   
        int mes = dataAtual.getMonthValue(); 
        int doisUltimosDigitosAno = ano % 100; 
        int semestre = (mes <= 6) ? 1 : 2;

        Random random = new Random();
        int parteAleatoria = random.nextInt(100000);

        String sequencia = String.format("%02d%d%05d", doisUltimosDigitosAno, semestre, parteAleatoria);
        aluno.setMatricula(sequencia);
        return sequencia;
    }

    public boolean verificarValidade(Aluno aluno) {
        if (aluno.getMatricula() == null) {
            return true;
        } else {
            return false;
        }
    }
}
