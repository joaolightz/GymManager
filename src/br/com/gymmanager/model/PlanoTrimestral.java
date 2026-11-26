package br.com.gymmanager.model;

public class PlanoTrimestral extends Plano {
    @Override
    public double calculaValor() {
        return this.valorBase * 2.5;
    }

    @Override
    public boolean estaEmDia() {
        return false;
    }
}
