package br.com.gymmanager.exceptions;

public class AlunoJaExistenteException extends Exception {
    public AlunoJaExistenteException() {
        super("O aluno já está matriculado na academia.");
    }
}
