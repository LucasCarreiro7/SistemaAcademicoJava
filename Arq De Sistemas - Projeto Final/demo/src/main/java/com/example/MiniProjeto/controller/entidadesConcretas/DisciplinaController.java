package com.example.MiniProjeto.controller.entidadesConcretas;

import java.util.List;

import com.example.MiniProjeto.controller.interfaces.iEntidadesController;
import com.example.MiniProjeto.model.entidade.Disciplina;
import com.example.MiniProjeto.model.service.entidadesConcretas.DisciplinaService;
import com.example.MiniProjeto.model.service.interfaces.iEntidadesService;

public class DisciplinaController implements iEntidadesController<Disciplina>{
    iEntidadesService<Disciplina> disciplinaService = new DisciplinaService();

    public DisciplinaController() {
        carregarDados();
    }

    @Override
    public void carregarDados() {
        disciplinaService.criarListaNoArmazenamento();
    }

    public boolean dadosRecebidosDaApi() {
        return disciplinaService.dadosRecebidosDaApi();
    }    

    @Override
    public boolean estaVazia() {
        return disciplinaService.estaVazia();
    }

    @Override
    public List<Disciplina> listar() {
        return disciplinaService.listar();
    }

    @Override
    public Disciplina buscarPorId(int id) {
        return disciplinaService.buscarPorId(id);
    }

}
