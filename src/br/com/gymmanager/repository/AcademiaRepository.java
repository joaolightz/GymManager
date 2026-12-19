package br.com.gymmanager.repository;

import br.com.gymmanager.model.Academia;

import java.io.*;

public class AcademiaRepository {
    File pasta = new File("data");
    File arquivo = new File("data/academia.csv");

    public void salvar(Academia a) throws IOException {
        if(!pasta.exists()) pasta.mkdirs();

        File temp = new File("data/academia.csv.temp");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(temp, false))) {
            bw.write(a.getNome());
        }

        if(arquivo.exists() && !arquivo.delete()) {
            throw new IOException("Não foi possível apagar o arquivo original.");
        }
        if(!temp.renameTo(arquivo)) {
            throw new IOException("Não foi possível renomear o arquivo temporário.");
        }
    }
    public Academia carregar() throws IOException {
        if (!pasta.exists()) pasta.mkdirs();
        if (!arquivo.exists()) arquivo.createNewFile();

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String nome = br.readLine();
            if(nome == null || nome.isBlank()) return null;
            return new Academia(nome);
        }
    }
}
