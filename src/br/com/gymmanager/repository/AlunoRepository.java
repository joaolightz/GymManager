package br.com.gymmanager.repository;


import br.com.gymmanager.model.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class AlunoRepository {
    File pasta = new File("data");
    File arquivo = new File("data/alunos.csv");

    public void salvar(Set<Aluno> lista) throws IOException {
        if(!pasta.exists()) pasta.mkdirs();

        File temp = new File("data/alunos.csv.temp");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(temp, false))) {
            for(Aluno a : lista) {
                bw.write(a.getNome() + ";");
                bw.write(a.getCpf() + ";");
                bw.write(a.getPlano().toString() + ";");
                if(a.getTreino() != null) {
                    bw.write("true" + ";");
                } else {
                    bw.write("false" + ";");
                }
                bw.newLine();
                if(a.getTreino() != null) {
                    new TreinoRepository(a).salvar();
                }
            }
        }

        if(arquivo.exists() && !arquivo.delete()) {
            throw new IOException("Não foi possível apagar o arquivo original.");
        }
        if(!temp.renameTo(arquivo)) {
            throw new IOException("Não foi possível renomear o arquivo temporário.");
        }
    }
    public List<Aluno> carregar() throws IOException {
        List<Aluno> lista = new ArrayList<>();
        List<String> ignoradas = new ArrayList<>();

        if(!arquivo.exists()) arquivo.createNewFile();

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            int numero = 0;
            while((linha = br.readLine()) != null) {
                numero++;
                if(linha.isBlank()) continue;

                try {
                    String[] atributo = linha.split(";");
                    if(atributo.length > 4) {
                        if(atributo[0].isBlank() || atributo[1].isBlank()) throw new IllegalArgumentException("nome ou CPF inválidos informados!");
                        Aluno aluno = new Aluno(atributo[0], atributo[1]);
                        Plano plano = switch (atributo[2]) {
                            case "Plano Mensal" -> new PlanoMensal();
                            case "Plano Trimestral" -> new PlanoTrimestral();
                            case "Plano Anual" -> new PlanoAnual();
                            case "Plano Cancelado" -> new PlanoCancelado();
                            default -> throw new IllegalArgumentException("plano desconhecido informado!");
                        };
                        aluno.setPlano(plano);
                        aluno.getPlano().setVencimentoData(LocalDate.parse(atributo[3]));
                        if(atributo[4].equals("true")) {
                            aluno.setTreino(new TreinoRepository(aluno).carregar());
                        }
                        lista.add(aluno);
                    } else {
                        throw new IllegalArgumentException("atributos inválidos informados.");
                    }
                } catch (IllegalArgumentException | DateTimeParseException | IOException e) {
                    System.out.println("Linha " + numero + " ignorada: " + e.getMessage());
                    ignoradas.add(linha);
                }
            }
        }
        if(!ignoradas.isEmpty()) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("data/alunos_ignorados.csv", true))) {
                for(String i : ignoradas) {
                    bw.write(i);
                    bw.newLine();
                }
            }
        }
        return lista;
    }
}