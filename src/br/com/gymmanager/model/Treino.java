package br.com.gymmanager.model;

import java.util.List;

public class Treino {
    private final String objetivo;
    private List<Exercicio> exercicios;
    public Treino(String obj) {
        this.objetivo = obj;
    }

    public void setExercicios(List<Exercicio> exercicios) {
        this.exercicios = exercicios;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public String getExercicios() {
        StringBuilder sb = new StringBuilder();
        for(Exercicio ex : exercicios) {
           sb.append(ex.toString()).append("\n");
        }
        return sb.toString();
    }
}
