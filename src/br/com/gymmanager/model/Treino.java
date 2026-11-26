package br.com.gymmanager.model;

import java.util.List;

public class Treino {
    private String objetivo;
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
        String msg = "";
        for(Exercicio ex : exercicios) {
           msg += ex.toString();
        }
        return msg;
    }
}
