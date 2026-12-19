package br.com.gymmanager.model;

public class PlanoAnual extends Plano {
    public PlanoAnual() {
        super("Plano Anual", 365);
    }

    @Override
    public double calculaValor() {
        return (this.valorBase * 9.5) / 12;
    }

    @Override
    public void renovarAssinatura() {
        this.intoDuracao(365);
    }
}
