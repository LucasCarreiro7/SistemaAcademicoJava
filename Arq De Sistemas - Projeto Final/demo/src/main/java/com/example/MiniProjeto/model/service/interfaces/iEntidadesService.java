package com.example.MiniProjeto.model.service.interfaces;

import java.util.List;

public interface iEntidadesService<O> {
    public List<O> getAll();
    public void criarListaNoArmazenamento();
    public List<O> listar();
    public O buscarPorId(int id);
    public boolean estaVazia();
    public boolean dadosRecebidosDaApi();
}
