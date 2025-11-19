package com.example.MiniProjeto.model.armazenamento;

import java.util.List;

public interface iArmazenamento<O> {
    String listaAlunos = null;

    public List<O> getLista();
}
