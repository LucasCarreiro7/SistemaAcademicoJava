package com.example.MiniProjeto.model.service.entidadesConcretas;

import java.util.List;

import com.example.MiniProjeto.model.apiClient.concretas.BibliotecaApiClient;
import com.example.MiniProjeto.model.apiClient.interfaces.iApiClient;
import com.example.MiniProjeto.model.armazenamento.BibliotecaArmazenamento;
import com.example.MiniProjeto.model.entidade.Biblioteca;
import com.example.MiniProjeto.model.factory.concretas.BibliotecaFactory;
import com.example.MiniProjeto.model.factory.interfaces.iFactory;
import com.example.MiniProjeto.model.service.interfaces.iEntidadesService;

public class BibliotecaService implements iEntidadesService<Biblioteca> {
    private iApiClient apiClient = new BibliotecaApiClient();
    private iFactory<Biblioteca> factory = new BibliotecaFactory();
    private BibliotecaArmazenamento armazenamento = new BibliotecaArmazenamento();
    String json;
    
    @Override
    public List<Biblioteca> getAll() {
        json = apiClient.buscarJson();       
        return factory.criarLista(json);      
    }
    
    public boolean dadosRecebidosDaApi() {
        return json == null;
    }

    public void criarListaNoArmazenamento() {
        armazenamento.listaLivros.clear();    
        armazenamento.listaLivros.addAll(getAll()); 
    }
    
    @Override
    public boolean estaVazia() {
        return armazenamento.listaLivros.isEmpty();
    }
    
    public List<Biblioteca> getListaLivros() {
        return armazenamento.listaLivros;
    }

    public Biblioteca buscarPorId(int id) {
        for (Biblioteca livro : armazenamento.listaLivros) {
            if (livro.getId() == id) {
                return livro;
            }
        }
        return null;
    }

    public List<Biblioteca> listar() {
        return armazenamento.listaLivros;
    }


}
