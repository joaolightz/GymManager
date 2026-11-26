package br.com.gymmanager.exceptions;

public class AlunoNaoEncontradoException extends RuntimeException {
    public AlunoNaoEncontradoException() {
        super("O aluno informado na busca não foi encontrado.");
    }
}
