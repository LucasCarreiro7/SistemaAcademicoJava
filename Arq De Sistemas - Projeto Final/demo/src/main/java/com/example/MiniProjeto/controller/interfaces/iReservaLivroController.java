package com.example.MiniProjeto.controller.interfaces;

import com.example.MiniProjeto.model.entidade.Aluno;
import com.example.MiniProjeto.model.entidade.Biblioteca;

public interface iReservaLivroController {
    boolean reservarLivro(Aluno aluno, Biblioteca livro);
    boolean cancelar(Aluno aluno, Biblioteca livro);
}
