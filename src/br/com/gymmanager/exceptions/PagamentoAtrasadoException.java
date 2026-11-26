package br.com.gymmanager.exceptions;

public class PagamentoAtrasadoException extends RuntimeException {
    public PagamentoAtrasadoException(String message) {
        super(message);
    }
}
