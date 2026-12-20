package br.com.gymmanager.repository;

import br.com.gymmanager.model.Aluno;
import br.com.gymmanager.model.Exercicio;
import br.com.gymmanager.model.Treino;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TreinoRepository {
    Aluno aluno;
    File pasta = new File("data/treino");
    File arquivo;

    public TreinoRepository(Aluno a) {
        this.aluno = a;
        arquivo = new File("data/treino/" + aluno.getCpf() + ".csv");
    }

    public void salvar() throws IOException {
        if(!pasta.exists()) pasta.mkdirs();

        File temp = new File(arquivo + ".temp");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(temp, false))) {
            bw.write(aluno.getTreino().getObjetivo() + ";");
            bw.write(String.valueOf(aluno.getTreino().exerciciosSize()));
            for(Exercicio e : aluno.getTreino().getExercicios()) {
                bw.newLine();
                bw.write(e.getNome() + ";");
                bw.write(e.getSeries() + ";");
                bw.write(e.getRepeticoes() + ";");
            }
        }
        if(arquivo.exists() && !arquivo.delete()) {
            throw new IOException("Não foi possível apagar o arquivo original.");
        }
        if(!temp.renameTo(arquivo)) {
            throw new IOException("Não foi possível renomear o arquivo temporário.");
        }
    }

    public Treino carregar() throws IOException {
        List<Exercicio> exercicioList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha1 = br.readLine();
            if(linha1 != null) {
                String[] cabecalho = linha1.split(";");
                if(cabecalho.length > 1) {
                    Treino treino = new Treino(cabecalho[0]);
                    int loop = Integer.parseInt(cabecalho[1]);
                    if(loop < 0) throw new IllegalArgumentException("Quantidade de exercícios inválida no cabeçalho");
                    for(int i = 0; i < loop; i++) {
                        String linha = br.readLine();
                        if(linha != null) {
                            String[] atributo = linha.split(";");
                            if(atributo.length > 2) {
                                Exercicio exercicio = new Exercicio(atributo[0], atributo[1], atributo[2]);
                                exercicioList.add(exercicio);
                            } else {
                                throw new IllegalArgumentException("Exercício com dados incompletos: " + linha);
                            }
                        } else {
                            throw new IllegalArgumentException("Treino com menos exercícios do que o cabeçalho informa");
                        }
                    }
                    String extra;
                    while((extra = br.readLine()) != null) {
                        if(!extra.isBlank()) throw new IllegalArgumentException("Treino com mais exercícios do que o cabeçalho informa");
                    }
                    treino.setExercicios(exercicioList);
                    return treino;
                } else {
                    throw new IllegalArgumentException("Cabeçalho do treino inválido");
                }
            } else {
                throw new IllegalArgumentException(arquivo.getName() + ": Arquivo de treino vazio");
            }
        }
    }
}
