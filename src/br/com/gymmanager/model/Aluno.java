package br.com.gymmanager.model;

public class Aluno extends Pessoa implements Comparable<Aluno> {
    private static int proximaMatricula = 1;
    private final int matricula;
    private Plano plano;
    private Treino treino;
    protected static byte ordenacao = 1; // Ordenando por padrão por nome

    public Aluno(String nome, String cpf) {
        super(nome, cpf);
        this.matricula = proximaMatricula++;
    }

    public double calcularMensalidade() {
        return this.plano.calculaValor();
    }

    public void fazerCheckin() {

    }

    public void setTreino(Treino t) {
        treino = t;
    }

    public void setPlano(Plano plano) {
        this.plano = plano;
    }

    public String nomePlano() {
        String namePlano = "Unkown";
        if(plano instanceof PlanoMensal) namePlano = "Mensal";
        if(plano instanceof PlanoTrimestral) namePlano = "Trimestral";
        if(plano instanceof PlanoAnual) namePlano = "Anual";

        return namePlano;
    }

    @Override
    public String toString() {
        String message = "| Aluno: " + getNome() + " | Plano: " + nomePlano() + " | Mensalidade: " + calcularMensalidade() + " |\n";
        message += "Treino: " + treino.getObjetivo() + "\n";
        message += treino.getExercicios();
        return message;
    }

    @Override
    public int compareTo(Aluno outro) {
        if(ordenacao == 1) {
            if (!this.getNome().equals(outro.getNome())) {
                return -1;
            } else {
                return 1;
            }
        } else {
            if(this.calcularMensalidade() > outro.calcularMensalidade()) {
                return -1;
            } else {
                return 1;
            }
        }
    }
}
