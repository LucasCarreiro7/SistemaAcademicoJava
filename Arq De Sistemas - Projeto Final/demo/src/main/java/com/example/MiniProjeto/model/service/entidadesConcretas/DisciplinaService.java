package com.example.MiniProjeto.model.service.entidadesConcretas;

import java.util.List;

import com.example.MiniProjeto.model.apiClient.concretas.DisciplinaApiClient;
import com.example.MiniProjeto.model.apiClient.interfaces.iApiClient;
import com.example.MiniProjeto.model.armazenamento.DisciplinaArmazenamento;
import com.example.MiniProjeto.model.entidade.Disciplina;
import com.example.MiniProjeto.model.factory.concretas.DisciplinaFactory;
import com.example.MiniProjeto.model.factory.interfaces.iFactory;
import com.example.MiniProjeto.model.service.interfaces.iEntidadesService;

public class DisciplinaService implements iEntidadesService<Disciplina> {
    private iApiClient apiClient = new DisciplinaApiClient();
    private iFactory<Disciplina> factory = new DisciplinaFactory();
    private DisciplinaArmazenamento armazenamento = new DisciplinaArmazenamento();
    String json;

    @Override
    public List<Disciplina> getAll() {
        json = apiClient.buscarJson();       
        return factory.criarLista(json);      
    }

    public boolean dadosRecebidosDaApi() {
        return json == null;
    }    

    public void criarListaNoArmazenamento() {
        armazenamento.listaDisciplinas.clear();    
        armazenamento.listaDisciplinas.addAll(getAll()); 
    }

    @Override
    public boolean estaVazia() {
        return armazenamento.listaDisciplinas.isEmpty();
    }
    
    public List<Disciplina> getDisciplinasAlunos() {
        return armazenamento.listaDisciplinas;
    }

    public Disciplina buscarPorId(int id) {
        for (Disciplina disciplina : armazenamento.listaDisciplinas) {
            if (disciplina.getId() == id) {
                return disciplina;
            }
        }
        return null;
    }

    public List<Disciplina> listar() {
        // System.out.println("=== Lista de Disciplinas Armazenadas ===");
        // for (Disciplina disciplina : armazenamento.listaDisciplinas) {
        //     System.out.println(disciplina.toString());
        // }
        return armazenamento.listaDisciplinas;
    }


}
