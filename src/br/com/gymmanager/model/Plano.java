package br.com.gymmanager.model;

import br.com.gymmanager.interfaces.Pagavel;

public abstract class Plano implements Pagavel {
    private String nome;
    private double valorBase = 149.90;
}
