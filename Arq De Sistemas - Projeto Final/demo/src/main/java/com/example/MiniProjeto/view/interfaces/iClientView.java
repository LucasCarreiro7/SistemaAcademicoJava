package com.example.MiniProjeto.view.interfaces;

import com.example.MiniProjeto.model.entidade.Aluno;
import com.example.MiniProjeto.model.entidade.Biblioteca;
import com.example.MiniProjeto.model.entidade.Disciplina;

public interface iClientView {
    int iniciarMenu();
    int iniciarAluno();
    int listarOpcoes();
    Aluno capturarAluno(int id);
    void exibirDadosDoAluno(Aluno aluno);
    void exibirAlunos();
    void exibirDisciplinas();
    void exibirLivros();
    Disciplina capturarIdDisciplina();
    Biblioteca capturarIdLivro();
    void matricularNaDisciplina(Aluno aluno, Disciplina disciplina);
    void cancelarMatriculaNaDisciplina(Aluno aluno, Disciplina disciplina);
    void reservarLivro(Aluno aluno, Biblioteca livro);
    void devolucaoDeLivro(Aluno aluno, Biblioteca livro);
    void listasVazias();
    void gerarMatricula(Aluno aluno);
    void iniciarSistema();
    void navegacao();

}
