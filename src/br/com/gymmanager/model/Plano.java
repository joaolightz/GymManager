package br.com.gymmanager.model;

import br.com.gymmanager.interfaces.Pagavel;

import java.time.LocalDate;

public abstract class Plano implements Pagavel {
    private final String nome;
    private LocalDate vencimentoData;
    protected double valorBase = 149.90;

    Plano(String nomePlano, int duracao)
    {
        this.nome = nomePlano;
        vencimentoData = hoje().plusDays(duracao);
    }

    public String getNome() {
        return nome;
    }

    public void setVencimentoData(LocalDate vencimentoData) {
        this.vencimentoData = vencimentoData;
    }

    public LocalDate getVencimentoData() {
        return vencimentoData;
    }

    @Override
    public boolean estaEmDia() {
        return !vencimentoData.isBefore(hoje());
    }

    protected void intoDuracao(int duracao) {
        if(!estaEmDia()) {
            vencimentoData = hoje().plusDays(duracao);
        }
        else {
            vencimentoData = vencimentoData.plusDays(duracao);
        }
    }
    private LocalDate hoje() {
        return LocalDate.now();
    }

    @Override
    public String toString() {
        return getNome() + ";" + getVencimentoData();
    }
}
