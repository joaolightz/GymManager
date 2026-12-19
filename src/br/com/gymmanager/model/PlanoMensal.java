package br.com.gymmanager.model;

public class PlanoMensal extends Plano {
    public PlanoMensal() {
        super("Plano Mensal", 30);
    }

    @Override
    public double calculaValor() {
        return this.valorBase;
    }

    @Override
    public void renovarAssinatura() {
        this.intoDuracao(30);
    }
}
