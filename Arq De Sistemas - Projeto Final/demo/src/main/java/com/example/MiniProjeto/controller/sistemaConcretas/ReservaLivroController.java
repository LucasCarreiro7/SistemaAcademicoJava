package com.example.MiniProjeto.controller.sistemaConcretas;

import com.example.MiniProjeto.controller.interfaces.iReservaLivroController;
import com.example.MiniProjeto.model.entidade.Aluno;
import com.example.MiniProjeto.model.entidade.Biblioteca;
import com.example.MiniProjeto.model.service.interfaces.iSistemaService;
import com.example.MiniProjeto.model.service.sistemaConcretas.ReservaLivroService;

public class ReservaLivroController implements iReservaLivroController {
    iSistemaService<Aluno, Biblioteca> reservaService = new ReservaLivroService();

    public boolean reservarLivro(Aluno aluno, Biblioteca livro) {
        reservaService.verificarValidade(aluno, livro);
        if (reservaService.verificarValidade(aluno, livro)) {
            reservaService.processar(aluno, livro);
            return true;
        } else {
            return false;
        }
    }

    public boolean cancelar(Aluno aluno, Biblioteca livro) {
        return reservaService.cancelar(aluno, livro);
    }
    
}
