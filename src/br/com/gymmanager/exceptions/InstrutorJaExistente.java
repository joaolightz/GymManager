package br.com.gymmanager.exceptions;

public class InstrutorJaExistente extends Exception {
    public InstrutorJaExistente() {
        super("O instrutor já está cadastrado na academia.");
    }
}
