package br.com.gymmanager.exceptions;

public class PagamentoAtrasadoException extends Exception {
    public PagamentoAtrasadoException() {
        super("Não foi possível fazer o checkin, pendência financeira em aberta.");
    }
}
