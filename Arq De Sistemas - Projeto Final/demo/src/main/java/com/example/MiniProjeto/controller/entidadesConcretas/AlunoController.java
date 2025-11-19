package com.example.MiniProjeto.controller.entidadesConcretas;

import java.util.List;

import com.example.MiniProjeto.controller.interfaces.iEntidadesController;
import com.example.MiniProjeto.model.entidade.Aluno;
import com.example.MiniProjeto.model.service.entidadesConcretas.AlunoService;
import com.example.MiniProjeto.model.service.interfaces.iEntidadesService;

public class AlunoController implements iEntidadesController<Aluno> {
    iEntidadesService<Aluno> alunoService = new AlunoService();

    public AlunoController() {
        carregarDados();
    }

    @Override
    public void carregarDados() {
        alunoService.criarListaNoArmazenamento();
    }

    public boolean dadosRecebidosDaApi() {
        return alunoService.dadosRecebidosDaApi();
    }

    @Override
    public boolean estaVazia() {
        return alunoService.estaVazia();
    }


    
    public Aluno buscarPorId(int id) {
        return alunoService.buscarPorId(id);
    }

    @Override
    public List<Aluno> listar(){
        return alunoService.listar();
    }

}
