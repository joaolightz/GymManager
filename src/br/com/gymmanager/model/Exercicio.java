package br.com.gymmanager.model;

public class Exercicio {
    private String nome;
    private String series;
    private String repeticoes;

    public Exercicio(String nome, String series, String repeticoes) {
        this.nome = nome;
        this.series = series;
        this.repeticoes = repeticoes;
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
        String message = "| Exercício: " + nome + " | Séries: " + series + " | Repetições: " + repeticoes + " |\n";
        return message;
    }
}
