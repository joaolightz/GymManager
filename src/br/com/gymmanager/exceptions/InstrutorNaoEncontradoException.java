package br.com.gymmanager.exceptions;

public class InstrutorNaoEncontradoException extends Exception {
    public InstrutorNaoEncontradoException() throws NullPointerException {
        super("O instrutor informado na busca não foi encontrado.");
    }
}
