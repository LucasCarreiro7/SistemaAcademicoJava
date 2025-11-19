package com.example.MiniProjeto.model.entidade;

import java.util.ArrayList;
import java.util.List;

public class Aluno {
    private int id;
    private String nome;
    private String curso;
    private String modalidade;
    private String status;
    protected List<Disciplina> disciplinasEmCurso = new ArrayList<>();
    protected List<Biblioteca> livrosReservados = new ArrayList<>();
    protected int contDisciplinas;
    protected String matricula;    

    @Override
    public String toString() {
        return "Id: " + id + " - Nome: " + nome + " - Curso: " + curso + " - Modalidade: " + modalidade + " - Status: " + status + " - Total de disciplinas em curso: " + contDisciplinas + " - Matrícula: " + matricula;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCurso() {
        return curso;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }
    public String getModalidade() {
        return modalidade;
    }
    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public int getContDisciplinas() {
        return contDisciplinas;
    }
    public void setContDisciplinas(int contDisciplinas) {
        this.contDisciplinas = contDisciplinas;
    }
    public List<Disciplina> getDisciplinasEmCurso() {
        return disciplinasEmCurso;
    }
    public void setDisciplinasEmCurso(List<Disciplina> disciplinasEmCurso) {
        this.disciplinasEmCurso = disciplinasEmCurso;
    }
    public List<Biblioteca> getLivrosReservados() {
        return livrosReservados;
    }
    public void setLivrosReservados(List<Biblioteca> livrosReservados) {
        this.livrosReservados = livrosReservados;
    }
    public String getMatricula() {
        return matricula;
    }
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    

}
