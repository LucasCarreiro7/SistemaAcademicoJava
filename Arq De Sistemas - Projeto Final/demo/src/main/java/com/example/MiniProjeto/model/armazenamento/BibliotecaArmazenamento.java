package com.example.MiniProjeto.model.armazenamento;

import java.util.ArrayList;
import java.util.List;

import com.example.MiniProjeto.model.entidade.Biblioteca;

public class BibliotecaArmazenamento implements iArmazenamento<Biblioteca> {
    public List<Biblioteca> listaLivros = new ArrayList<>();

    @Override
    public List<Biblioteca> getLista() {
        return listaLivros;
    }
}
