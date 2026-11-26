package br.com.gymmanager.model;

public class PlanoAnual extends Plano {
    @Override
    public double calculaValor() {
        return this.valorBase * 9.5;
    }

    @Override
    public boolean estaEmDia() {
        return false;
    }
}
