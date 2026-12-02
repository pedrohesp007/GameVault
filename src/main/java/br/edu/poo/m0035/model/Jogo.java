package br.edu.poo.m0035.model;

public class Jogo {

    private int id;
    private String titulo;
    private String genero;
    private String plataforma;
    private double nota;
    private double horasJogadas;
    private String status;
    private Colecao colecao;

    public Jogo() {
    }

    public Jogo(int id, String titulo, String genero,
                String plataforma, double nota,
                double horasJogadas, String status,
                Colecao colecao) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.plataforma = plataforma;
        this.nota = nota;
        this.horasJogadas = horasJogadas;
        this.status = status;
        this.colecao = colecao;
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

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public double getHorasJogadas() {
        return horasJogadas;
    }

    public void setHorasJogadas(double horasJogadas) {
        this.horasJogadas = horasJogadas;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Colecao getColecao() {
        return colecao;
    }

    public void setColecao(Colecao colecao) {
        this.colecao = colecao;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Titulo: " + titulo
                + " | Genero: " + genero
                + " | Plataforma: " + plataforma
                + " | Nota: " + nota
                + " | Horas jogadas: " + horasJogadas
                + " | Status: " + status
                + " | Colecao: "
                + (colecao != null ? colecao.getNome() : "Sem colecao");
    }
}