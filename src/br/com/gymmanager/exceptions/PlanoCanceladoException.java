package br.com.gymmanager.exceptions;

public class PlanoCanceladoException extends RuntimeException {
    public PlanoCanceladoException() {
        super("O aluno informado está com o plano cancelado.");
    }
}
