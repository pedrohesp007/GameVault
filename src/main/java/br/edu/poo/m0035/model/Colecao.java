package br.edu.poo.m0035.model;

import java.time.LocalDate;

public class Colecao {

    private int id;
    private String nome;
    private String descricao;
    private LocalDate dataCriacao;

    public Colecao() {
        this.dataCriacao = LocalDate.now();
    }

    public Colecao(int id, String nome, String descricao,
                   LocalDate dataCriacao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.dataCriacao = dataCriacao;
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Nome: " + nome
                + " | Descricao: " + descricao
                + " | Criada em: " + dataCriacao;
    }
}