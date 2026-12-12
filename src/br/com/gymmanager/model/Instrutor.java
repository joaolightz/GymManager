package br.com.gymmanager.model;

import java.util.List;

public class Instrutor extends Pessoa {
    private String especialidade;

    public Instrutor(String nome, String cpf, String especialidade) {
        super(nome, cpf);
        if(especialidade.isBlank()) throw new IllegalArgumentException("Especialidade nula ou vazia informada.");
        this.especialidade = especialidade;
    }

    public Treino montarTreino(Aluno a, String obj, List<Exercicio>listaExercicios) {
        if(obj.isBlank()) throw new IllegalArgumentException("Objetivo nulo ou vazio informado.");
        Treino treinoMontado = new Treino(obj);
        treinoMontado.setExercicios(listaExercicios);
        a.setTreino(treinoMontado);
        return treinoMontado;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Instrutor: ").append(getNome()).append(" | Especialidade: ").append(getEspecialidade());
        return sb.toString();
    }
}
