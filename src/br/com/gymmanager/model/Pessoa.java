package br.com.gymmanager.model;

import java.util.*;

public class Pessoa {
    private final String nome;
    private final String cpf;

    public Pessoa(String nome, String cpf) {
        if(cpf == null) throw new IllegalArgumentException("CPF nulo informado.");
        String cpfLimpo = cpf.replaceAll("\\D", "").replace(";", "");
        if(nome == null || cpfLimpo.isEmpty() || nome.replace(";", "").isBlank()) {
            throw new IllegalArgumentException("Nome/CPF nulo ou vazio informado");
        }
        if(cpfLimpo.length() != 11) {
            throw new IllegalArgumentException("CPF inválido informado.");
        }
        this.nome = nome.replace(";", "").trim();
        this.cpf = cpfLimpo;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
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
        return "| Nome: " + this.nome + " | CPF: " + this.cpf;
    }
}
