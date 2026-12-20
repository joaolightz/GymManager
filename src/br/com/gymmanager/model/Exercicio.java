package br.com.gymmanager.model;

public class Exercicio {
    private String nome;
    private String series;
    private String repeticoes;

    public Exercicio(String nome, String series, String repeticoes) {
        if(nome.isBlank() || series.isBlank() || repeticoes.isBlank()) throw new IllegalArgumentException("Atributo de exercício nulo ou vazio informado.");
        this.nome = nome.replace(";", "");
        this.series = series.replace(";", "");
        this.repeticoes = repeticoes.replace(";", "");
    }

    public String getSeries() {
        return series;
    }

    public void setSeries(String series) {
        this.series = series;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRepeticoes() {
        return repeticoes;
    }

    public void setRepeticoes(String repeticoes) {
        this.repeticoes = repeticoes;
    }

    @Override
    public String toString() {
        return "| Exercício: " + nome + " | Séries: " + series + " | Repetições: " + repeticoes + " |";
    }
}
