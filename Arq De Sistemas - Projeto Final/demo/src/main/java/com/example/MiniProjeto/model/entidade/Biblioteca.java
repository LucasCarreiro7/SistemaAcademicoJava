package com.example.MiniProjeto.model.entidade;

public class Biblioteca {
    private int id;
    private String titulo;
    private String autor;
    private int ano;
    protected String status;
    
    @Override
    public String toString() {
        return "Id: " + id + " - Titulo: " + titulo + " - Autor: " + autor + " - Ano: " + ano + " - Status: "
                + status;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public int getAno() {
        return ano;
    }
    public void setAno(int ano) {
        this.ano = ano;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    
}
