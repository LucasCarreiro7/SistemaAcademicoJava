package com.example.MiniProjeto.model.service.interfaces;

public interface iSistemaService<O, E> {
    public boolean verificarValidade(O o, E e); 
    public void processar(O o, E e);
    public boolean cancelar(O o, E e);
}
