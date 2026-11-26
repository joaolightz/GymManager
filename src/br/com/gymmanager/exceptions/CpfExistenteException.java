package br.com.gymmanager.exceptions;

public class CpfExistenteException extends RuntimeException {
    public CpfExistenteException() {
        super("Já existe uma pessoa com esse CPF.");
    }
}
