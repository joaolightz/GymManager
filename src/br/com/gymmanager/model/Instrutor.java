package br.com.gymmanager.model;

import java.util.List;

public class Instrutor extends Pessoa {
    private String especialidade;

    public Instrutor(String nome, String cpf, String especialidade) {
        super(nome, cpf);
        if(especialidade == null) throw new IllegalArgumentException("Especialidade nula informada.");
        this.especialidade = especialidade.replace(";", "");
        if(this.especialidade.isBlank()) throw new IllegalArgumentException("Especialidade vazia informada.");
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
