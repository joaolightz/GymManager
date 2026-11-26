package br.com.gymmanager.model;

import br.com.gymmanager.exceptions.AlunoNaoEncontradoException;

import java.util.*;

public class Academia {
    private Map<String, Aluno> mapaAlunos = new HashMap<>();
    private Set<Aluno> listaAlunos = new LinkedHashSet<>();
    private int matriculados;

    public void matricular(Aluno a, Plano p) {
        listaAlunos.add(a);
        mapaAlunos.put(a.getCpf(), a);
        a.setPlano(p);
        matriculados++;
    }
    public Aluno buscarAluno(String cpf) throws AlunoNaoEncontradoException {
        if(mapaAlunos.get(cpf) != null) {
            return mapaAlunos.get(cpf);
        } else {
            throw new AlunoNaoEncontradoException();
        }
    }
    public List listarInadimplementes() {
        List<Aluno> devedores = new ArrayList<>();
        return devedores;
    }

    public int getMatriculados() {
        return matriculados;
    }

    public List<Aluno> alunosPorNome() {
        List<Aluno> copia = new ArrayList<>(listaAlunos);
        copia.sort(Comparator.comparing(Aluno::getNome));
        return copia;
    }

    public List<Aluno> alunosPorMensalidade() {
        List<Aluno> copia = new ArrayList<>(listaAlunos);
        copia.sort(Comparator.comparingDouble(Aluno::calcularMensalidade));
        return copia;
    }

    public List<Aluno> alunosPorPlano() {
        List<Aluno> copia = new ArrayList<>(listaAlunos);
        copia.sort(Comparator.comparing(a -> a.getPlano().getNome()));
        return copia;
    }

    public String toString(List<Aluno> ordenacao) {
        String message = "";
        for(Aluno nome : ordenacao) {
            message += "| Aluno: " + nome.getNome() + " | Mensalidade: " + nome.calcularMensalidade() + " |\n";
        }
        return message;
    }
}
