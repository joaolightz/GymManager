package br.com.gymmanager.model;

import br.com.gymmanager.exceptions.AlunoJaExistenteException;
import br.com.gymmanager.exceptions.AlunoNaoEncontradoException;
import br.com.gymmanager.exceptions.PlanoInvalidoException;

import java.util.*;

public class Academia {
    private final Map<String, Aluno> mapaAlunos = new HashMap<>();
    private final Set<Aluno> listaAlunos = new LinkedHashSet<>();
    public final Set<Aluno> checkIns = new LinkedHashSet<>();

    public void matricular(Aluno a, Plano p) throws AlunoJaExistenteException {
        if(listaAlunos.contains(a)) {
            throw new AlunoJaExistenteException();
        }
        if(p == null) throw new PlanoInvalidoException("Plano inválido na matrícula");
        listaAlunos.add(a);
        mapaAlunos.put(a.getCpf(), a);
        a.setPlano(p);
    }
    public Aluno buscarAluno(String cpf) throws AlunoNaoEncontradoException {
        Aluno alunoBusca = mapaAlunos.get(cpf);
        if(alunoBusca != null) {
            return alunoBusca;
        } else {
            throw new AlunoNaoEncontradoException();
        }
    }

    public int getMatriculados() {
        return listaAlunos.size();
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

    public List<Aluno> alunosPorMatricula() {
        List<Aluno> copia = new ArrayList<>(listaAlunos);
        copia.sort(Comparator.comparing(Aluno::getMatricula));
        return copia;
    }

    public String toString(List<Aluno> ordenacao) {
        StringBuilder sb = new StringBuilder();
        sb.append("Lista de Alunos: \n");
        for(Aluno a : ordenacao) {
            sb.append("| Aluno: ").append(a.getNome()).append(" (").append(a.getMatricula()).append(") ");
            sb.append("| Mensalidade: ").append(a.calcularMensalidade()).append(" | Plano: ").append(a.getPlano().getNome());
            sb.append(" |\n");
        }
        return sb.toString();
    }
}
