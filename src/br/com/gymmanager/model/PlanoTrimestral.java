package br.com.gymmanager.model;

public class PlanoTrimestral extends Plano {
    public PlanoTrimestral() {
        super("Plano Trimestral");
    }

    @Override
    public double calculaValor() {
        return this.valorBase * 2.5;
    }

    @Override
    public boolean estaEmDia() {
        return false;
    }
}
