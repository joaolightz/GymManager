package br.com.gymmanager.repository;

import br.com.gymmanager.exceptions.CpfExistenteException;
import br.com.gymmanager.model.Instrutor;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class InstrutorRepository {

    File pasta = new File("data");
    File arquivo = new File("data/instrutores.csv");

    public void salvar(Set<Instrutor> instrutores) throws IOException {
        if(!pasta.exists()) pasta.mkdirs();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo, false))) {
            for(Instrutor i : instrutores) {
                bw.write(i.getNome() + ";");
                bw.write(i.getCpf() + ";");
                bw.write(i.getEspecialidade());
                bw.newLine();
            }
        }
    }
    public List<Instrutor> carregar() throws IOException {
        List<Instrutor> lista = new ArrayList<>();

        if(!arquivo.exists()) return lista;
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while((linha = br.readLine()) != null) {
                String[] atributo = linha.split(";");
                if(atributo.length > 2) {
                    try {
                        if(atributo[0].isBlank() || atributo[1].isBlank() || atributo[2].isBlank())  throw new IllegalArgumentException("Atributo nulo ou vazio carregado");
                        lista.add(new Instrutor(atributo[0], atributo[1], atributo[2]));
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
            }
        }
        return lista;
    }
}
