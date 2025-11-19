package com.example.MiniProjeto.model.service.sistemaConcretas;

import com.example.MiniProjeto.model.entidade.Aluno;
import com.example.MiniProjeto.model.entidade.Biblioteca;
import com.example.MiniProjeto.model.service.interfaces.iSistemaService;

public class ReservaLivroService implements iSistemaService<Aluno, Biblioteca> {
    public boolean verificarValidade(Aluno aluno, Biblioteca livro) {
        if (livro.getStatus().equals("Indisponível") || aluno.getStatus().equals("Trancado") || aluno.getStatus().equals("Cancelado")) {
            return false;
        } else {
            return true;
        }
    }

    public void processar(Aluno aluno, Biblioteca livro) {
        livro.setStatus("Indisponível");
        aluno.getLivrosReservados().add(livro);
    }

    public boolean cancelar(Aluno aluno, Biblioteca livro) {
        if (!aluno.getLivrosReservados().contains(livro)) {
            return false;
        } else {
            aluno.getLivrosReservados().remove(livro);
            livro.setStatus("Disponível");
            return true;
        }
    }
}
