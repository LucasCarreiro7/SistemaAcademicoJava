package com.example.MiniProjeto.model.factory.interfaces;

import java.util.List;

public interface iFactory<O> {
    public List<O> criarLista(String json);
}
