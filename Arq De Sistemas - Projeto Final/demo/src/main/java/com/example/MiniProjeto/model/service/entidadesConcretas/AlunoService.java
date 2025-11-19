package com.example.MiniProjeto.model.service.entidadesConcretas;

import java.util.List;

import com.example.MiniProjeto.model.apiClient.concretas.AlunoApiClient;
import com.example.MiniProjeto.model.apiClient.interfaces.iApiClient;
import com.example.MiniProjeto.model.armazenamento.AlunosArmazenamento;
import com.example.MiniProjeto.model.entidade.Aluno;
import com.example.MiniProjeto.model.factory.concretas.AlunoFactory;
import com.example.MiniProjeto.model.factory.interfaces.iFactory;
import com.example.MiniProjeto.model.service.interfaces.iEntidadesService;

public class AlunoService implements iEntidadesService<Aluno> {

    private iApiClient apiClient = new AlunoApiClient();
    private iFactory<Aluno> factory = new AlunoFactory();
    protected AlunosArmazenamento armazenamento = new AlunosArmazenamento();
    String json;

    @Override
    public List<Aluno> getAll() {
        json = apiClient.buscarJson();       
        return factory.criarLista(json);      
    }

    public boolean dadosRecebidosDaApi() {
        return json == null;
    }

    public void criarListaNoArmazenamento() {
        armazenamento.listaAlunos.clear();    
        armazenamento.listaAlunos.addAll(getAll());
    }

    public boolean estaVazia() {
        return armazenamento.listaAlunos.isEmpty();
    }
    
    public List<Aluno> getListaAlunos() {
        return armazenamento.listaAlunos;
    }

    public Aluno buscarPorId(int id) {
        for (Aluno aluno : armazenamento.listaAlunos) {
            if (aluno.getId() == id) {
                return aluno;
            }
        }
        return null;
    }

    public List<Aluno> listar() {  
        return armazenamento.listaAlunos;
    }

}
