package br.com.gymmanager.exceptions;

public class SemInadimplentesException extends Exception {
    public SemInadimplentesException() {
        super("Não há alunos inadimplentes.");
    }
}
