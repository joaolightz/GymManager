package br.com.gymmanager.repository;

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

        File temp = new File("data/instrutores.csv.temp");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(temp, false))) {
            for(Instrutor i : instrutores) {
                bw.write(i.getNome() + ";");
                bw.write(i.getCpf() + ";");
                bw.write(i.getEspecialidade());
                bw.newLine();
            }
        }

        if(arquivo.exists() && !arquivo.delete()) {
            throw new IOException("Não foi possível apagar o arquivo original.");
        }
        if(!temp.renameTo(arquivo)) {
            throw new IOException("Não foi possível renomear o arquivo temporário.");
        }
    }
    public List<Instrutor> carregar() throws IOException {
        List<Instrutor> lista = new ArrayList<>();
        List<String> ignoradas = new ArrayList<>();

        if(!arquivo.exists()) return lista;
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            int numero = 0;

            while((linha = br.readLine()) != null) {
                numero++;
                if(linha.isBlank()) continue;
                String[] atributo = linha.split(";");
                if(atributo.length > 2) {
                    try {
                        if(atributo[0].isBlank() || atributo[1].isBlank() || atributo[2].isBlank())  throw new IllegalArgumentException("Atributo nulo ou vazio carregado");
                        lista.add(new Instrutor(atributo[0], atributo[1], atributo[2]));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Linha " + numero + " ignorada: " + e.getMessage());
                        ignoradas.add(linha);
                    }
                } else {
                    System.out.println("Linha " + numero + " ignorada: atributos inválidos.");
                    ignoradas.add(linha);
                }
            }
        }

        if(!ignoradas.isEmpty()) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("data/instrutores_ignorados.csv", true))) {
                for(String i : ignoradas) {
                    bw.write(i);
                    bw.newLine();
                }
            }
        }
        return lista;
    }
}
