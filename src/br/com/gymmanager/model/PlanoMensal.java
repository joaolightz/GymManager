package br.com.gymmanager.model;

public class PlanoMensal extends Plano {
    public PlanoMensal() {
        super("Plano Mensal");
    }

    @Override
    public double calculaValor() {
        return this.valorBase;
    }

    @Override
    public boolean estaEmDia() {
        return false;
    }
}
