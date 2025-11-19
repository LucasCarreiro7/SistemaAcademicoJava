package com.example.MiniProjeto.controller.interfaces;
import java.util.List;

public interface iEntidadesController<O> {
    public void carregarDados();
    public O buscarPorId(int id);
    public List<O> listar();
    public boolean estaVazia();
    public boolean dadosRecebidosDaApi();
}
