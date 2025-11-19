package com.example.MiniProjeto.controller.entidadesConcretas;

import java.util.List;

import com.example.MiniProjeto.controller.interfaces.iEntidadesController;
import com.example.MiniProjeto.model.entidade.Biblioteca;
import com.example.MiniProjeto.model.service.entidadesConcretas.BibliotecaService;
import com.example.MiniProjeto.model.service.interfaces.iEntidadesService;

public class BibliotecaController implements iEntidadesController<Biblioteca> {
    iEntidadesService<Biblioteca> bibliotecaService = new BibliotecaService();

    public BibliotecaController() {
        carregarDados();
    }

    @Override
    public void carregarDados() {
        bibliotecaService.criarListaNoArmazenamento();
    }

    public boolean dadosRecebidosDaApi() {
        return bibliotecaService.dadosRecebidosDaApi();
    }
    
    @Override
    public boolean estaVazia() {
        return bibliotecaService.estaVazia();
    }
    
    @Override
    public List<Biblioteca> listar() {
        return bibliotecaService.listar();
    }

    @Override
    public Biblioteca buscarPorId(int id) {
        return bibliotecaService.buscarPorId(id);
    }
}
