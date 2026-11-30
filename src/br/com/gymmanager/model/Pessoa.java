package br.com.gymmanager.model;

import br.com.gymmanager.exceptions.CpfExistenteException;

import java.util.*;

public class Pessoa {
    private String nome;
    private final String cpf;
    private final static Map<String, Pessoa> mapaPessoasPorNome = new HashMap<>();
    private final static Map<String, Pessoa> mapaPessoasPorCpf = new HashMap<>();
    private final static Set<Pessoa> listaPessoas = new LinkedHashSet<>();

    public Pessoa(String nome, String cpf) {
        if(mapaPessoasPorCpf.containsKey(cpf)) {
            throw new CpfExistenteException();
        }
        this.nome = nome;
        this.cpf = cpf;
        listaPessoas.add(this);
        mapaPessoasPorNome.put(nome, this);
        mapaPessoasPorCpf.put(cpf, this);
    }

    public Pessoa buscarPessoa(String name) {
        return mapaPessoasPorNome.get(name);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void removerPessoa(Pessoa pessoa) {
        mapaPessoasPorCpf.remove(pessoa.getCpf());
        mapaPessoasPorNome.remove(pessoa.getNome());
        listaPessoas.remove(pessoa);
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
