package br.com.gymmanager.model;

public class PlanoCancelado extends Plano {
    public PlanoCancelado() {
        super("Plano Cancelado", 0);
    }

    @Override
    public boolean estaEmDia() {
        return false;
    }

    @Override
    public double calculaValor() {
        return 0;
    }

    @Override
    public void renovarAssinatura() {
        this.intoDuracao(0);
    }
}
