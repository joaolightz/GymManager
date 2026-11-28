package br.com.gymmanager;

import br.com.gymmanager.exceptions.*;
import br.com.gymmanager.model.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Academia academiaDeBairro = new Academia();
        Aluno a1 = null; Aluno a2 = null; Aluno a3 = null; Aluno a4 = null; Aluno a5 = null;
        try {
            a1 = new Aluno("João", "1000");
            a2 = new Aluno("Kemilly", "1001");
            a3 = new Aluno("Beatriz", "1002");
            a4 = new Aluno("Alice", "1003");
            a5 = new Aluno("Nobru", "1000"); // Já existe esse CPF
        } catch (CpfExistenteException e) {
            System.out.println("\nErro: " + e.getMessage() + "\n");
        }

        Instrutor i1 = new Instrutor("João Victor", "1004", "Hipertrofia");
        Instrutor i2 = new Instrutor("John Cena", "1005", "Emagrecimento");

        try {
            academiaDeBairro.cadastrarInstrutor(i1);
            // academiaDeBairro.cadastrarInstrutor(i2);
            academiaDeBairro.cadastrarInstrutor(i1); // Instrutor já cadastrado
        } catch (InstrutorJaExistente e) {
            System.out.println("Erro: " + e.getMessage() + "\n");
        }

        try {
            academiaDeBairro.removerInstrutor(i2); // Erro: instrutor nao encontrado, nao foi cadastrado
        } catch (InstrutorNaoEncontradoException e) {
            System.out.println(e.getMessage());
        }

        try {
            academiaDeBairro.matricular(a1, new PlanoAnual());
            academiaDeBairro.matricular(a2, new PlanoMensal());
            academiaDeBairro.matricular(a3, new PlanoTrimestral());
            academiaDeBairro.matricular(a4, new PlanoAnual());
            academiaDeBairro.matricular(a1, new PlanoAnual()); // Aluno já matriculado
        } catch (AlunoJaExistenteException e) {
            System.out.println("Erro: " + e.getMessage() + "\n");
        }

        a4.getPlano().cancelarAssinatura();

        try {
            a1.fazerCheckin(academiaDeBairro);
            a2.fazerCheckin(academiaDeBairro);
            a3.fazerCheckin(academiaDeBairro);
            a4.fazerCheckin(academiaDeBairro);
        } catch (PagamentoAtrasadoException e) {
            System.out.println("Erro: " + e.getMessage() + "\n");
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

        try {
            System.out.println("Resultado da Busca: " + academiaDeBairro.buscarAluno("5000").getNome());
        } catch (AlunoNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage() + "\n");
        }

        try {
            System.out.println("Resultado da Busca: " + academiaDeBairro.buscarInstrutor("5000").getNome());
        } catch (InstrutorNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage() + "\n");
        }

        a1.getPlano().cancelarAssinatura();

        try {
            System.out.println(academiaDeBairro.listarInadimplentes());
        } catch (SemInadimplentesException e) {
            System.out.println(e.getMessage());
        }

        academiaDeBairro.removerInadimplentes();
    }
}
