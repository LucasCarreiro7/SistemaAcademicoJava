package com.example.MiniProjeto.model.entidade;

public class Disciplina {
    private int id;
    private String curso;
    private String nome;
    private int vagas;
    private int alunosMatriculados;

    
    @Override
    public String toString() {
        return "Id: " + id + " - Curso: " + curso + " - Nome: " + nome + " - Vagas: " + vagas + " - Alunos Matriculados: " + alunosMatriculados;
    }
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getCurso() {
        return curso;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getVagas() {
        return vagas;
    }
    public void setVagas(int vagas) {
        this.vagas = vagas;
    }
    public int getAlunosMatriculados() {
        return alunosMatriculados;
    }
    
    public void setAlunosMatriculados(int alunosMatriculados) {
        this.alunosMatriculados = alunosMatriculados;
    }
    
    
}
