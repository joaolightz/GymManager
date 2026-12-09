package br.com.gymmanager.model;

import br.com.gymmanager.interfaces.Pagavel;

import java.time.LocalDate;

public abstract class Plano implements Pagavel {
    private String nome;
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

    public LocalDate getDataVencimento() {
        return vencimentoData;
    }

    @Override
    public boolean estaEmDia() {
        if(vencimentoData.isBefore(hoje()) || vencimentoData.isEqual(hoje())) {
            return false;
        }
        return true;
    }

    protected void setDuracao(int duracao) {
        if(!estaEmDia()) vencimentoData = hoje().plusDays(duracao);
        else vencimentoData = vencimentoData.plusDays(duracao);
    }

    private LocalDate hoje() {
        return LocalDate.now();
    }

    @Override
    public void cancelarPlano() {
        nome = "Sem Plano";
        valorBase = 0;
        vencimentoData = hoje();
    }
}
