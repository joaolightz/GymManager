package br.com.gymmanager.model;

import br.com.gymmanager.exceptions.*;
import br.com.gymmanager.repository.AcademiaRepository;
import br.com.gymmanager.repository.AlunoRepository;
import br.com.gymmanager.repository.InstrutorRepository;
import br.com.gymmanager.repository.TreinoRepository;

import java.io.IOException;
import java.time.format.DateTimeParseException;
import java.util.*;

public class Academia {
    private String nome;
    private final Map<String, Aluno> mapaAlunos = new HashMap<>();
    private final Set<Aluno> listaAlunos = new LinkedHashSet<>();
    private final Map<String, Instrutor> mapaInstrutores = new HashMap<>();
    private final Set<Instrutor> listaInstrutores = new LinkedHashSet<>();
    private final Set<Aluno> checkList = new LinkedHashSet<>();
    private final InstrutorRepository instrutorRepository = new InstrutorRepository();
    private final AlunoRepository alunoRepository = new AlunoRepository();

    public Academia(String nome) throws IOException {
        this.nome = nome;
        try {
            carregarAlunos(alunoRepository.carregar());
        } catch (IllegalArgumentException | DateTimeParseException e) {
            System.out.println(e.getMessage());
        }
        try {
            carregarInstrutores(instrutorRepository.carregar());
        } catch (IllegalArgumentException | DateTimeParseException e) {
            System.out.println(e.getMessage());
        }
    }

    public void carregarInstrutores(List<Instrutor> lista) {
        for(Instrutor i : lista) {
            try {
                if(mapaAlunos.containsKey(i.getCpf())) {
                    throw new CpfExistenteException();
                }
                if(listaInstrutores.contains(i)) {
                    throw new InstrutorJaExistenteException();
                }
                listaInstrutores.add(i);
                mapaInstrutores.put(i.getCpf(), i);
            } catch (InstrutorJaExistenteException | CpfExistenteException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void salvarInstrutores() throws IOException {
        instrutorRepository.salvar(listaInstrutores);
    }

    public void salvarAlunos() throws IOException {
        alunoRepository.salvar(listaAlunos);
    }

    public void carregarAlunos(List<Aluno> lista) {
        for(Aluno a : lista) {
            try {
                if(mapaInstrutores.containsKey(a.getCpf())) {
                    throw new CpfExistenteException();
                }
                if(listaAlunos.contains(a)) {
                    throw new AlunoJaExistenteException();
                }
                listaAlunos.add(a);
                mapaAlunos.put(a.getCpf(), a);
            } catch (AlunoJaExistenteException | CpfExistenteException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void cadastrarInstrutor(Instrutor i) throws InstrutorJaExistenteException, IOException {
        if(mapaAlunos.containsKey(i.getCpf())) {
            throw new CpfExistenteException();
        }
        if(listaInstrutores.contains(i)) {
            throw new InstrutorJaExistenteException();
        }
        listaInstrutores.add(i);
        mapaInstrutores.put(i.getCpf(), i);
        instrutorRepository.salvar(listaInstrutores);
    }

    public void matricular(Aluno a, Plano p) throws AlunoJaExistenteException, IOException {
        if(mapaInstrutores.containsKey(a.getCpf())) {
            throw new CpfExistenteException();
        }
        if(cpfLivre(a.getCpf())) {
            if(p == null) throw new PlanoInvalidoException();
            listaAlunos.add(a);

            mapaAlunos.put(a.getCpf(), a);
            a.setPlano(p);
            alunoRepository.salvar(listaAlunos);
        } else {
            if(mapaAlunos.containsKey(a.getCpf())) throw new AlunoJaExistenteException();
        }
    }

    public String getNome() {
        return nome;
    }
    public int getMatriculados() {
        return listaAlunos.size();
    }

    public boolean cpfLivre(String cpf) {
        return !mapaInstrutores.containsKey(cpf) && !mapaAlunos.containsKey(cpf);
    }

    public Aluno buscarAluno(String cpf) throws AlunoNaoEncontradoException {
        String cpfLimpo;
        if(cpf != null) {
            cpfLimpo = cpf.replaceAll("\\D", "");
        } else throw new IllegalArgumentException("CPF nulo informado.");
        Aluno alunoBusca = mapaAlunos.get(cpfLimpo);
        if(alunoBusca != null) {
            return alunoBusca;
        } else {
            throw new AlunoNaoEncontradoException();
        }
    }
    public Instrutor buscarInstrutor(String cpf) throws InstrutorNaoEncontradoException {
        String cpfLimpo;
        if(cpf != null) {
            cpfLimpo = cpf.replaceAll("\\D", "");
        } else throw new IllegalArgumentException("CPF nulo informado.");
        Instrutor instrutorBusca = mapaInstrutores.get(cpfLimpo);
        if(instrutorBusca != null) {
            return instrutorBusca;
        } else {
            throw new InstrutorNaoEncontradoException();
        }
    }

    public List<Aluno> alunosPorNome() {
        List<Aluno> copia = new ArrayList<>(listaAlunos);
        copia.sort(Comparator.comparing(Aluno::getNome, String.CASE_INSENSITIVE_ORDER));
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

    public void checkIn(Aluno aluno) throws CheckInJaRealizadoException {
        if(checkList.contains(aluno)) throw new CheckInJaRealizadoException();
        checkList.add(aluno);
    }
    public void checkOut(Aluno aluno) throws AlunoNaoPresenteException {
        if(!checkList.contains(aluno)) throw new AlunoNaoPresenteException();
        checkList.remove(aluno);
    }

    public String listarPresentes() {
        if(checkList.isEmpty()) {
            return "Não há alunos presentes na academia.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Lista de alunos presentes na academia: ");
        for(Aluno a : checkList) {
            sb.append("\n| ").append(a.getNome());
        }
        return sb.toString();
    }

    public void removerInstrutor(Instrutor instrutor) throws InstrutorNaoEncontradoException, IOException {
        if(!listaInstrutores.contains(instrutor)) {
            throw new InstrutorNaoEncontradoException();
        }
        listaInstrutores.remove(instrutor);
        mapaInstrutores.remove(instrutor.getCpf());
        instrutorRepository.salvar(listaInstrutores);
    }
    public void removerCheckin(Aluno aluno) {
        checkList.remove(aluno);
    }

    public String listarInadimplentes() throws SemInadimplentesException {
        List<Aluno> inadimplentes = new ArrayList<>();
        for(Aluno a : listaAlunos) {
            if(!a.getPlano().estaEmDia() && !(a.getPlano() instanceof PlanoCancelado)) inadimplentes.add(a);
        }
        if(inadimplentes.isEmpty()) throw new SemInadimplentesException();

        StringBuilder sb = new StringBuilder();
        sb.append("Lista de Inadimplentes:");
        for(Aluno a : inadimplentes) {
            sb.append("\n| Inadimplente: ").append(a.getNome());
        }
        sb.append("\nTotal de Inadimplentes: ").append(inadimplentes.size());
        return sb.toString();
    }
    public String removerInadimplentes() throws SemInadimplentesException, IOException {
        boolean achou = false;
        for(Aluno a : listaAlunos) {
            if(a.getPlano().estaEmDia() || a.getPlano() instanceof PlanoCancelado) continue;
            achou = true;
            break;
        }
        if(!achou) throw new SemInadimplentesException();
        StringBuilder sb = new StringBuilder();
        Iterator<Aluno> it = listaAlunos.iterator();
        while(it.hasNext()) {
            Aluno a = it.next();
            if(!a.getPlano().estaEmDia() && !(a.getPlano() instanceof PlanoCancelado)) {
                sb.append("\n").append("Inadimplente: ").append(a.getNome()).append(" (").append(a.getPlano().getNome()).append(") removido.");
                it.remove();
                mapaAlunos.remove(a.getCpf());
                checkList.remove(a);
            }
        }
        alunoRepository.salvar(listaAlunos);
        return sb.toString();
    }

    public String toString(List<Aluno> ordenacao) {
        StringBuilder sb = new StringBuilder();
        sb.append("Lista de Alunos: \n");
        for(Aluno a : ordenacao) {
            sb.append("| Aluno: ").append(a.getNome());
            sb.append("| Mensalidade: ").append(String.format("%.2f", a.calcularMensalidade())).append(" | Plano: ").append(a.getPlano().getNome())
                    .append(" (Data de Vencimento: ").append(a.getPlano().getVencimentoData().toString()).append(")");
            sb.append(" |\n");
        }
        sb.append("\nLista de Instrutores: \n");
        List<Instrutor> copia = new ArrayList<>(listaInstrutores);
        for(Instrutor i : copia) {
            sb.append("| Instrutor: ").append(i.getNome());
            sb.append(" | Especialidade: ").append(i.getEspecialidade());
            sb.append(" |\n");
        }
        return sb.toString();
    }
}
