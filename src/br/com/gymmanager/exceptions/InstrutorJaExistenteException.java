package br.com.gymmanager.exceptions;

public class InstrutorJaExistenteException extends Exception {
    public InstrutorJaExistenteException() {
        super("O instrutor já está cadastrado na academia.");
    }
}
