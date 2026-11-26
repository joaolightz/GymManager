package br.com.gymmanager.model;

public class Aluno extends Pessoa {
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

    public void fazerCheckin(Academia p) {
        if(plano.estaEmDia()) {
            p.checkIns.add(this);
        }
    }

    public void fazerCheckout(Academia p) {
        p.checkIns.remove(this);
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
        String message = "| Aluno: " + getNome() + " (" + getMatricula() + ") | Plano: " + plano.getNome() + " | Mensalidade: " + calcularMensalidade() + " |\n";
        message += "Treino: " + treino.getObjetivo() + "\n";
        message += treino.getExercicios();
        return message;
    }
}
