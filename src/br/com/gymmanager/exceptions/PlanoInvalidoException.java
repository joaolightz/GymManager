package br.com.gymmanager.exceptions;

public class PlanoInvalidoException extends RuntimeException {
    public PlanoInvalidoException() {
        super("Plano inválido informado.");
    }
}
