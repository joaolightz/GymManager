package br.com.gymmanager.model;

import java.util.List;

public class Instrutor extends Pessoa {
    private String especialidade;

    public Instrutor(String nome, String cpf) {
        super(nome, cpf);
    }

    public Treino montarTreino(Aluno a, String obj, List<Exercicio>listaExercicios) {
        Treino treinoMontado = new Treino(obj);
        treinoMontado.setExercicios(listaExercicios);
        a.setTreino(treinoMontado);
        return treinoMontado;
    }
}
