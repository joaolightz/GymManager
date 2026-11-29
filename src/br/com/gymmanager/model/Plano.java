package br.com.gymmanager.model;

import br.com.gymmanager.interfaces.Pagavel;

public abstract class Plano implements Pagavel {
    private String nome;
    private int duracao;
    protected double valorBase = 149.90;

    Plano(String nomePlano, int duracao)
    {
        this.nome = nomePlano;
        this.duracao = duracao;
    }

    public String getNome() {
        return nome;
    }

    public int getDuracao() {
        return duracao;
    }

    @Override
    public boolean estaEmDia() {
        if(duracao > 0) return true;
        return false;
    }

    protected void setDuracao(int duracao) {
        this.duracao += duracao;
    }

    @Override
    public void cancelarPlano() {
        nome = "Sem Plano";
        valorBase = 0;
    }
}
