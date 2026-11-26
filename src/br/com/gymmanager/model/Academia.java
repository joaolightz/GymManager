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
    public Aluno buscarAluno(String cpf) {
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

    public short getMatriculados() {
        return matriculados;
    }

    public void ordenarAlunosPorNome() {
        Collections.sort(listaAlunos);
    }

    public void ordenarAlunosPorMensalidade() {
        Aluno.ordenacao = 2;
        Collections.sort(listaAlunos);
    }

    @Override
    public String toString() {
        String message = "";
        for(Aluno nome : listaAlunos) {
            message += "| Aluno: " + nome.getNome() + " | Mensalidade: " + nome.calcularMensalidade() + " |\n";
        }
        return message;
    }
}
