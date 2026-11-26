package br.com.gymmanager.model;

public class PlanoMensal extends Plano {

    @Override
    public double calculaValor() {
        return this.valorBase;
    }

    @Override
    public boolean estaEmDia() {
        return false;
    }
}
