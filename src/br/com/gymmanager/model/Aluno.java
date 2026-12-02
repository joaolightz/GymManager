package br.com.gymmanager.model;

import br.com.gymmanager.exceptions.AlunoJaExistenteException;
import br.com.gymmanager.exceptions.AlunoNaoEncontradoException;
import br.com.gymmanager.exceptions.PagamentoAtrasadoException;

public class Aluno extends Pessoa {
    private static int proximaMatricula = 1;
    private final int matricula;
    private Plano plano;
    private Treino treino;

    public Aluno(String nome, String cpf) {
        super(nome, cpf);
        this.matricula = proximaMatricula++;
    }

    public double calcularMensalidade() {
        return this.plano.calculaValor();
    }

    public void fazerCheckin(Academia p) throws PagamentoAtrasadoException, AlunoJaExistenteException {
        if(plano.estaEmDia()) {
            try {
                p.checkIn(this);
            } catch (AlunoJaExistenteException e) {
                throw new AlunoJaExistenteException();
            }
        } else {
            throw new PagamentoAtrasadoException();
        }
    }

    public void fazerCheckout(Academia p) throws AlunoNaoEncontradoException {
        try {
            p.checkOut(this);
        } catch (AlunoNaoEncontradoException e) {
            throw new AlunoNaoEncontradoException();
        }
    }

    public int getMatricula() {
        return matricula;
    }

    public void setTreino(Treino t) {
        treino = t;
    }

    public void setPlano(Plano plano) {
        this.plano = plano;
    }

    public Plano getPlano() {
        return plano;
    }

    @Override
    public String toString() {
        String message = "| Aluno: " + getNome() + " (" + getMatricula() + ") | Plano: " + plano.getNome() + " (Dias restantes: " + plano.getDuracao() + ") | Mensalidade: " + calcularMensalidade() + " |\n";
        if(this.treino != null) {
            message += "Treino: " + treino.getObjetivo() + "\n";
            message += treino.getExercicios();
        }
        return message;
    }
}
