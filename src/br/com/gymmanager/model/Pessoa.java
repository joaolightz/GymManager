package br.com.gymmanager.model;

import br.com.gymmanager.exceptions.CpfExistenteException;

import java.util.*;

public class Pessoa {
    private String nome;
    private final String cpf;
    private final static Map<String, Pessoa> mapaPessoasPorCpf = new HashMap<>();
    private final static Set<Pessoa> listaPessoas = new LinkedHashSet<>();

    public Pessoa(String nome, String cpf) {
        if(cpf == null) throw new IllegalArgumentException("CPF nulo informado.");
        String cpfLimpo = cpf.replaceAll("\\D", "");
        if(nome == null || cpfLimpo.isEmpty() || nome.isBlank()) {
            throw new IllegalArgumentException("Nome/CPF nulo ou vazio informado");
        }
        if(cpfLimpo.length() != 11) {
            throw new IllegalArgumentException("CPF inválido informado.");
        }
        if(mapaPessoasPorCpf.containsKey(cpfLimpo)) {
            throw new CpfExistenteException();
        }
        this.nome = nome.trim();
        this.cpf = cpfLimpo;
        listaPessoas.add(this);
        mapaPessoasPorCpf.put(cpfLimpo, this);
    }

    public void setNome(String nome) {
        this.nome = nome.trim();
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void removerPessoa() {
        mapaPessoasPorCpf.remove(this.getCpf());
        listaPessoas.remove(this);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pessoa pessoa = (Pessoa) o;
        return Objects.equals(cpf, pessoa.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cpf);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<Pessoa> copia = new ArrayList<>(listaPessoas);
        sb.append("| Lista de Pessoas: \n");
        for(Pessoa p : copia) {
            sb.append("- Nome: ").append(p.getNome()).append(" | CPF: ").append(p.getCpf()).append(" \n");
        }
        return sb.toString();
    }
}
