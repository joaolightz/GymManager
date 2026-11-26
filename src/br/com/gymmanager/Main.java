package br.com.gymmanager;

import br.com.gymmanager.exceptions.AlunoJaExistenteException;
import br.com.gymmanager.exceptions.AlunoNaoEncontradoException;
import br.com.gymmanager.exceptions.CpfExistenteException;
import br.com.gymmanager.model.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Aluno a1 = new Aluno("João", "1000");
        Aluno a2 = new Aluno("Kemilly", "1001");
        Aluno a3 = new Aluno("Beatriz", "1002");
        Aluno a4 = new Aluno("Alice", "1003");
        Instrutor i1 = new Instrutor("João Victor", "1004");

/*
        try {
            Aluno a5 = new Aluno("Roberval", "1000"); // CPF Duplicado
        } catch (CpfExistenteException e) {
            System.out.println("\nErro: " + e.getMessage() + "\n");
        }
*/

        Academia academiaDeBairro = new Academia();
        try {
            academiaDeBairro.matricular(a1, new PlanoAnual());
            academiaDeBairro.matricular(a2, new PlanoMensal());
            academiaDeBairro.matricular(a3, new PlanoTrimestral());
            academiaDeBairro.matricular(a4, new PlanoAnual());
        } catch (AlunoJaExistenteException e) {
            System.out.println(e.getMessage());
        }

        List<Exercicio> listaExercicios = new ArrayList<>();
        Exercicio ex1 = new Exercicio("Supino reto com barra", "4", "8-10");
        Exercicio ex2 = new Exercicio("Supino inclinado com halteres", "3", "10-12");
        Exercicio ex3 = new Exercicio("Crucifixo na máquina (Peck deck) ", "3", "12-15");
        Exercicio ex4 = new Exercicio("Crossover na polia", "3", "12-15");
        Exercicio ex5 = new Exercicio("Flexão", "2", "Até a falha");
        listaExercicios.add(ex1); listaExercicios.add(ex2); listaExercicios.add(ex3); listaExercicios.add(ex4); listaExercicios.add(ex5);
        i1.montarTreino(a1, "Peito (Hipertrofia)", listaExercicios);

        // System.out.println(a1.toString()); Imprime as informações e treino do aluno 1

        System.out.println(academiaDeBairro.toString(academiaDeBairro.alunosPorMatricula())); // Imprime a lista de alunos da academia
/*
        try {
            System.out.println("Resultado da Busca: " + academiaDeBairro.buscarAluno("1000").getNome());
        } catch (AlunoNaoEncontradoException e) {
            System.out.println(e.getMessage());
        }
*/
    }
}
