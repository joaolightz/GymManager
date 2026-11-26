package br.com.gymmanager.exceptions;

public class AlunoNaoEncontradoException extends Exception {
    public AlunoNaoEncontradoException() throws NullPointerException {
        super("O aluno informado na busca não foi encontrado.");
    }
}
