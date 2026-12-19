package br.com.gymmanager.model;

public class PlanoTrimestral extends Plano {
    public PlanoTrimestral() {
        super("Plano Trimestral", 90);
    }

    @Override
    public double calculaValor() {
        return (this.valorBase * 2.5) / 3;
    }

    @Override
    public void renovarAssinatura() {
        this.intoDuracao(90);
    }
}
