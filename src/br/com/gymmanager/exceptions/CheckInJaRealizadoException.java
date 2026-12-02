package br.com.gymmanager.exceptions;

public class CheckInJaRealizadoException extends Exception {
    public CheckInJaRealizadoException() {
        super("O aluno informado já está presente na academia.");
    }
}
