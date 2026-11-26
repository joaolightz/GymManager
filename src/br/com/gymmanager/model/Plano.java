package br.com.gymmanager.model;

import br.com.gymmanager.interfaces.Pagavel;

public abstract class Plano implements Pagavel {
    private String nome;
    protected double valorBase = 149.90;

    Plano(String nomePlano)
    {
        this.nome = nomePlano;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public boolean estaEmDia() {
        return true;
    }
}
