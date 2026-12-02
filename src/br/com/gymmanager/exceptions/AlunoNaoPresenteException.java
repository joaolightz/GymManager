package br.com.gymmanager.exceptions;

public class AlunoNaoPresenteException extends Exception {
    public AlunoNaoPresenteException() {
        super("O aluno informado não está presente na academia.");
    }
}
