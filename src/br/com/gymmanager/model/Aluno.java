package br.com.gymmanager.model;

import br.com.gymmanager.exceptions.*;
import java.time.LocalDate;

public class Aluno extends Pessoa {
    private Plano plano;
    private Treino treino;

    public Aluno(String nome, String cpf) {
        super(nome, cpf);
    }

    public double calcularMensalidade() {
        if(this.plano == null) throw new PlanoInvalidoException();
        return this.plano.calculaValor();
    }

    public void fazerCheckin(Academia p) throws PagamentoAtrasadoException, CheckInJaRealizadoException {
        if(this.plano != null) {
            if(plano.estaEmDia()) {
                p.checkIn(this);
            } else if (this.plano instanceof PlanoCancelado) {
                throw new PlanoCanceladoException();
            } else {
                throw new PagamentoAtrasadoException();
            }
        } else throw new PlanoInvalidoException();
    }

    public void fazerCheckout(Academia p) throws AlunoNaoPresenteException {
        p.checkOut(this);
    }

    public void setTreino(Treino t) {
        treino = t;
    }

    public Treino getTreino() {
        return treino;
    }

    public void setPlano(Plano plano) {
        this.plano = plano;
    }

    public Plano getPlano() {
        return plano;
    }

    @Override
    public String toString() {
        String message = "| Aluno: " + getNome();
        if(this.plano != null) {
            message += " | Plano: " + plano.getNome() + " (Vencimento: " +
                    plano.getVencimentoData().toString() + ") | Mensalidade: " + String.format("%.2f", calcularMensalidade());
        }
        message += " |\n";
        if(this.treino != null) {
            message += "Treino: " + treino.getObjetivo() + "\n";
            message += treino.getExerciciosLista();
        }
        return message;
    }
}
