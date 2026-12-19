package br.com.gymmanager;

import br.com.gymmanager.exceptions.*;
import br.com.gymmanager.model.*;
import br.com.gymmanager.repository.AcademiaRepository;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static final int ENTRADA_INVALIDA = -5;
    static final AcademiaRepository academiaRepository = new AcademiaRepository();

    public static void main(String[] args) {
        try {
            iniciarPrograma();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void iniciarPrograma() throws IOException {
        Scanner scanner = new Scanner(System.in);
        Academia academiaC = academiaRepository.carregar();
        if(academiaC == null) {
            boolean continuar = false;
            do {
                System.out.println("========== GymManager ==========");
                System.out.println("Digite o nome da academia: ");
                String nome = scanner.nextLine();
                if(nome != null && !nome.isBlank()) {
                    Academia academia = new Academia(nome);
                    academiaRepository.salvar(academia);
                    abrirMenu(academia, scanner);
                    continuar = true;
                } else {
                    System.out.println("Erro: nome vazio ou nulo informado");
                }
            } while(!continuar);
        } else {
            abrirMenu(academiaC, scanner);
        }
    }

    public static void abrirMenu(Academia academia, Scanner scanner) {
        int i;
        do {
            System.out.println("========== " + academia.getNome() + " ==========");
            System.out.println("1. Alunos");
            System.out.println("2. Instrutores");
            System.out.println("3. Check-in / Check-out");
            System.out.println("4. Inadimplência");
            System.out.println("0. Sair");
            i = lerInt(scanner);
            switch (i) {
                case 1: {
                    menuAlunos(academia, scanner);
                    break;
                }
                case 2: {
                    menuInstrutores(academia, scanner);
                    break;
                }
                case 3: {
                    menuCheck(academia, scanner);
                    break;
                }
                case 4: {
                    menuInadimplentes(academia, scanner);
                    break;
                }
                case 0: {
                    scanner.close();
                    try {
                        academia.salvarAlunos();
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    }
                    try {
                        academia.salvarInstrutores();
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case ENTRADA_INVALIDA: {
                    System.out.println("Erro: utilize apenas números.");
                    break;
                }
                default: {
                    System.out.println("Erro: opção inválida.");
                    break;
                }
            }
        } while(i != 0);
    }
    public static void menuAlunos(Academia academia, Scanner scanner) {
        int i;
        do {
            System.out.println("========== " + academia.getNome() + " - Alunos ==========");
            System.out.println("1. Cadastrar e matricular (nome, CPF, plano)");
            System.out.println("2. Buscar por CPF");
            System.out.println("3. Listar (por nome / matrícula / mensalidade / plano)");
            System.out.println("4. Renovar plano");
            System.out.println("5. Cancelar plano");
            System.out.println("0. Voltar");
            i = lerInt(scanner);
            switch (i) {
                case 0: {
                    break;
                }
                case 1: {
                    String nome, cpf;
                    int plano;
                    Plano instancePlano = null;
                    boolean corrigir = false;
                    boolean naoMatriculou = false;
                    boolean cancelouMatricula = false;
                    boolean cpfExiste = false;
                    Aluno aluno = null;
                    do {
                        System.out.println("Digite o nome do aluno: ");
                        nome = scanner.nextLine();
                        System.out.println("Digite o CPF do aluno: ");
                        cpf = scanner.nextLine();
                        try {
                            String cpfLimpo = cpf.replaceAll("\\D", "");
                            if(academia.cpfLivre(cpfLimpo)) {
                                try {
                                    aluno = new Aluno(nome, cpfLimpo);
                                } catch (IllegalArgumentException e) {
                                    System.out.println(e.getMessage());
                                    cpfExiste = true;
                                    break;
                                }
                            } else {
                                throw new CpfExistenteException();
                            }
                        } catch (CpfExistenteException e) {
                            System.out.println(e.getMessage());
                            cpfExiste = true;
                            break;
                        }
                        do {
                            System.out.println("Informe o plano do aluno:");
                            System.out.println("1. Mensal");
                            System.out.println("2. Trimestral");
                            System.out.println("3. Anual");
                            System.out.println("0. Corrigir nome/CPF");
                            System.out.println("9. Cancelar cadastro");
                            plano = lerInt(scanner);
                            switch (plano) {
                                case 0: {
                                    corrigir = true;
                                    naoMatriculou = false;
                                    break;
                                }
                                case 1: {
                                    instancePlano = new PlanoMensal();
                                    corrigir = false;
                                    naoMatriculou = false;
                                    break;
                                }
                                case 2: {
                                    instancePlano = new PlanoTrimestral();
                                    corrigir = false;
                                    naoMatriculou = false;
                                    break;
                                }
                                case 3: {
                                    instancePlano = new PlanoAnual();
                                    corrigir = false;
                                    naoMatriculou = false;
                                    break;
                                }
                                case 9: {
                                    corrigir = false;
                                    naoMatriculou = false;
                                    cancelouMatricula = true;
                                    break;
                                }
                                case ENTRADA_INVALIDA: {
                                    System.out.println("Erro: utilize apenas números.");
                                    corrigir = true;
                                    naoMatriculou = true;
                                    break;
                                }
                                default: {
                                    System.out.println("Erro: opção inválida.");
                                    corrigir = true;
                                    naoMatriculou = true;
                                    break;
                                }
                            }
                        } while (naoMatriculou);
                    } while (corrigir);
                    if(cancelouMatricula) break;
                    if(cpfExiste) break;
                    try {
                        academia.matricular(aluno, instancePlano);
                        System.out.println("Aluno " + nome + " registrado com sucesso.");
                    } catch (AlunoJaExistenteException | PlanoInvalidoException | IOException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 2: {
                    System.out.println("Digite o CPF de busca: ");
                    String cpf = scanner.nextLine();
                    try {
                        Aluno aluno = academia.buscarAluno(cpf);
                        System.out.println("[Aluno Encontrado]: " + aluno.getNome() +
                                " | " + aluno.getPlano().getNome() +
                                " - Data de Vencimento: " + aluno.getPlano().getVencimentoData().toString() + ") | CPF: " + aluno.getCpf());
                    } catch (AlunoNaoEncontradoException | IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 3: {
                    if(academia.getMatriculados() == 0) {
                        System.out.println("Não há alunos matriculados na academia.");
                        break;
                    }
                    System.out.println("Escolha a ordem da lista:");
                    System.out.println("1. Alfabética");
                    System.out.println("2. Valor de Mensalidade");
                    System.out.println("3. Planos");
                    System.out.println("0. Voltar");
                    int ordem = lerInt(scanner);
                    switch (ordem) {
                        case 0: {
                            break;
                        }
                        case 1: {
                            StringBuilder sb = new StringBuilder();
                            for(Aluno x : academia.alunosPorNome()) {
                                sb.append(x.toString());
                            }
                            System.out.println(sb.toString().trim());
                            break;
                        }
                        case 2: {
                            StringBuilder sb = new StringBuilder();
                            for(Aluno x : academia.alunosPorMensalidade()) {
                                sb.append(x.toString());
                            }
                            System.out.println(sb.toString().trim());
                            break;
                        }
                        case 3: {
                            StringBuilder sb = new StringBuilder();
                            for(Aluno x : academia.alunosPorPlano()) {
                                sb.append(x.toString());
                            }
                            System.out.println(sb.toString().trim());
                            break;
                        }
                        case ENTRADA_INVALIDA: {
                            System.out.println("Erro: utilize apenas números.");
                            break;
                        }
                        default: {
                            System.out.println("Erro: opção inválida.");
                            break;
                        }
                    }
                    break;
                }
                case 4: {
                    int opcao;
                    System.out.println("Digite o CPF do aluno: ");
                    String cpf = scanner.nextLine();
                    boolean prosseguir = false;
                    try {
                        Aluno aluno = academia.buscarAluno(cpf);
                        do {
                            System.out.println("Aluno: " + aluno.getNome() + " | Modalidade: " + aluno.getPlano().getNome() +
                                    " | Data de Vencimento: " + aluno.getPlano().getVencimentoData().toString());
                            System.out.println("Confirme a renovação da mensalidade do aluno, os dias restantes do plano serão somados à renovação.");
                            System.out.println("1. Renovar");
                            System.out.println("0. Cancelar");
                            opcao = lerInt(scanner);
                            switch (opcao) {
                                case 1: {
                                    int novoPlano = -1;
                                    if(aluno.getPlano() instanceof PlanoCancelado) {
                                        do {
                                            System.out.println("Informe o NOVO plano do aluno:");
                                            System.out.println("1. Mensal");
                                            System.out.println("2. Trimestral");
                                            System.out.println("3. Anual");
                                            System.out.println("0. Cancelar");
                                            novoPlano = lerInt(scanner);
                                            switch(novoPlano) {
                                                case 1: {
                                                    aluno.setPlano(new PlanoMensal());
                                                    academia.salvarAlunos();
                                                    break;
                                                }
                                                case 2: {
                                                    aluno.setPlano(new PlanoTrimestral());
                                                    academia.salvarAlunos();
                                                    break;
                                                }
                                                case 3: {
                                                    aluno.setPlano(new PlanoAnual());
                                                    academia.salvarAlunos();
                                                    break;
                                                }
                                                case 0: {
                                                    prosseguir = true;
                                                    break;
                                                }
                                                case ENTRADA_INVALIDA: {
                                                    System.out.println("Erro: utilize apenas números.");
                                                    novoPlano = -1;
                                                    break;
                                                }
                                                default: {
                                                    System.out.println("- Plano inválido, selecione um plano correto.");
                                                    novoPlano = -1;
                                                    break;
                                                }
                                            }
                                        } while(novoPlano < 0);
                                    } else {
                                        aluno.getPlano().renovarAssinatura();
                                        academia.salvarAlunos();
                                    }
                                    if(novoPlano != 0) {
                                        System.out.println(aluno.getPlano().getNome() + " de " + aluno.getNome() + " renovado com sucesso. " +
                                                "(Nova Data de Vencimento: " + aluno.getPlano().getVencimentoData().toString() + ").");
                                        prosseguir = true;
                                    }
                                    break;
                                }
                                case 0: {
                                    prosseguir = true;
                                    break;
                                }
                                case ENTRADA_INVALIDA: {
                                    System.out.println("Erro: utilize apenas números.");
                                    break;
                                }
                                default: {
                                    System.out.println("Erro: opção inválida.");
                                    break;
                                }
                            }
                        } while(!prosseguir);
                    } catch (AlunoNaoEncontradoException | IOException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 5: {
                    int opcao;
                    boolean prosseguir = false;
                    System.out.println("Digite o CPF do aluno: ");
                    String cpf = scanner.nextLine();
                    try {
                        Aluno aluno = academia.buscarAluno(cpf);
                        if(!aluno.getPlano().estaEmDia()) {
                            System.out.println("- Seu plano já está suspenso.");
                            break;
                        }
                        do {
                            System.out.println("- Você tem certeza que quer cancelar o plano?");
                            System.out.println("1. Confirmar");
                            System.out.println("0. Cancelar");
                            opcao = lerInt(scanner);
                            switch (opcao) {
                                case 1: {
                                    academia.removerCheckin(aluno);
                                    aluno.setPlano(new PlanoCancelado());
                                    academia.salvarAlunos();
                                    System.out.println("Plano de " + aluno.getNome() + " cancelado.");
                                    prosseguir = true;
                                    break;
                                }
                                case 0: {
                                    prosseguir = true;
                                    break;
                                }
                                case ENTRADA_INVALIDA: {
                                    System.out.println("Erro: utilize apenas números.");
                                    break;
                                }
                                default: {
                                    System.out.println("Erro: opção inválida.");
                                    break;
                                }
                            }
                        } while(!prosseguir);
                    } catch (AlunoNaoEncontradoException | IOException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case ENTRADA_INVALIDA: {
                    System.out.println("Erro: utilize apenas números.");
                    break;
                }
                default: {
                    System.out.println("Erro: opção inválida.");
                    break;
                }
            }
        } while (i != 0);
    }
    public static void menuInstrutores(Academia academia, Scanner scanner) {
        int i;
        do {
            System.out.println("========== " + academia.getNome() + " - Instrutores ==========");
            System.out.println("1. Cadastrar");
            System.out.println("2. Buscar por CPF");
            System.out.println("3. Remover");
            System.out.println("4. Montar treino para aluno");
            System.out.println("0. Voltar");
            i = lerInt(scanner);
            switch(i) {
                case 1: {
                    int opcao;
                    boolean cadastrado = false;
                    do {
                        System.out.println("Digite o nome do Instrutor: ");
                        String nome = scanner.nextLine();
                        System.out.println("Digite o CPF do Instrutor: ");
                        String cpf = scanner.nextLine();
                        System.out.println("Digite a especialidade do Instrutor: ");
                        String especialidade = scanner.nextLine();
                        System.out.println("Nome: " + nome + " - CPF: " + cpf + " | Especialidade: " + especialidade);
                        System.out.println("1. Confirmar");
                        System.out.println("0. Corrigir nome/CPF/especialidade");
                        System.out.println("9. Cancelar cadastro");
                        opcao = lerInt(scanner);
                        switch (opcao) {
                            case 1: {
                                try {
                                    Instrutor instrutor = new Instrutor(nome, cpf, especialidade);
                                    academia.cadastrarInstrutor(instrutor);
                                    System.out.println("Instrutor " + nome + " registrado no sistema.");
                                    cadastrado = true;
                                } catch (CpfExistenteException | InstrutorJaExistenteException | IllegalArgumentException e) {
                                    System.out.println(e.getMessage());
                                } catch (IOException e) {
                                    System.out.println("Instrutor cadastrado, porém não foi possível salvar a alteração. Os dados serão perdidos ao reiniciar o programa.");
                                }
                                break;
                            }
                            case 9: {
                                System.out.println("- Cadastro de Instrutor cancelado");
                                cadastrado = true;
                                break;
                            }
                            case ENTRADA_INVALIDA: {
                                System.out.println("Erro: utilize apenas números.");
                                break;
                            }
                            default: {
                                System.out.println("Erro: opção inválida.");
                                break;
                            }
                        }
                    } while (!cadastrado);
                    break;
                }
                case 2: {
                    System.out.println("Digite o CPF de busca: ");
                    String cpf = scanner.nextLine();
                    try {
                        Instrutor instrutor = academia.buscarInstrutor(cpf);
                        System.out.println("[Instrutor Encontrado]: " + instrutor.getNome() +
                                " | CPF: " + instrutor.getCpf() +
                                " | Especialidade: " + instrutor.getEspecialidade());
                    } catch (InstrutorNaoEncontradoException | IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 3: {
                    System.out.println("Digite o CPF do Instrutor: ");
                    String cpf = scanner.nextLine();
                    try {
                        int opcao;
                        boolean continuar;
                        Instrutor instrutor = academia.buscarInstrutor(cpf);
                        do {
                            System.out.println("- Você está prestes a remover o Instrutor " +
                                    instrutor.getNome() + " do sistema, confirme: ");
                            System.out.println("1. Confirmar");
                            System.out.println("0. Cancelar");
                            opcao = lerInt(scanner);
                            switch (opcao) {
                                case 1: {
                                    academia.removerInstrutor(instrutor);
                                    System.out.println("Instrutor " + instrutor.getNome() + " removido do sistema.");
                                    continuar = true;
                                    break;
                                }
                                case 0: {
                                    continuar = true;
                                    break;
                                }
                                case ENTRADA_INVALIDA: {
                                    System.out.println("Erro: utilize apenas números.");
                                    continuar = false;
                                    break;
                                }
                                default: {
                                    System.out.println("Erro: opção inválida.");
                                    continuar = false;
                                    break;
                                }
                            }
                        } while(!continuar);
                    } catch (InstrutorNaoEncontradoException e) {
                        System.out.println(e.getMessage());
                    } catch (IOException e) {
                        System.out.println("Instrutor removido, porém não foi possível salvá-lo. As mudanças serão perdidas ao reiniciar o programa.");
                    }
                    break;
                }
                case 4: {
                    List<Exercicio> exercicioLista = new ArrayList<>();
                    boolean continuar = true;
                    String cpfInstrutor;
                    do {
                        System.out.println("Digite o CPF do Instrutor: ");
                        cpfInstrutor = scanner.nextLine();
                        try {
                            Instrutor instrutor = academia.buscarInstrutor(cpfInstrutor);
                            System.out.println("- Instrutor: " + instrutor.getNome() + ", digite o CPF do aluno alvo do treino: ");
                            String cpf = scanner.nextLine();
                            Aluno aluno = academia.buscarAluno(cpf);
                            System.out.println("- Aluno: " + aluno.getNome() + ", confirme o destinatário do treino: ");
                            System.out.println("1. Confirmar");
                            System.out.println("9. Corrigir dados (cpf)");
                            System.out.println("0. Cancelar montagem de Treino");
                            int opcao = lerInt(scanner);
                            switch (opcao) {
                                case 1: {
                                    boolean objetivoOk;
                                    do {
                                        objetivoOk = true;
                                        boolean montagem = true;
                                        System.out.println("Digite o Objetivo do Treino: ");
                                        String objetivo = scanner.nextLine();
                                        if(objetivo.isBlank()) {
                                            objetivoOk = false;
                                            System.out.println("Objetivo nulo ou vazio informado.");
                                            continue;
                                        }
                                        do {
                                            System.out.println("========== " + objetivo + " ==========");
                                            System.out.println("1. Adicionar Exercicio");
                                            System.out.println("2. Concluir Montagem");
                                            System.out.println("0. Cancelar Montagem");
                                            int opcaoMontagem = lerInt(scanner);
                                            switch (opcaoMontagem) {
                                                case 1: {
                                                    System.out.println("Digite o nome do Exercício: ");
                                                    String nomeExercicio = scanner.nextLine();
                                                    System.out.println("Digite a Quantidade de Séries: ");
                                                    String series = scanner.nextLine();
                                                    System.out.println("Digite a Quantidade de Repetições: ");
                                                    String repeticoes = scanner.nextLine();
                                                    try {
                                                        Exercicio exercicio = new Exercicio(nomeExercicio, series, repeticoes);
                                                        exercicioLista.add(exercicio);
                                                        System.out.println("- Exercício adicionado com sucesso na ficha de treino do aluno.");
                                                    } catch (IllegalArgumentException e) {
                                                        System.out.println(e.getMessage());
                                                    }
                                                    break;
                                                }
                                                case 2: {
                                                    if (exercicioLista.isEmpty()) {
                                                        System.out.println("- Você conclui a montagem sem adicionar nenhum exercício, montagem cancelada.");
                                                        montagem = false;
                                                        continuar = false;
                                                        break;
                                                    }
                                                    montagem = false;
                                                    continuar = false;
                                                    try {
                                                        instrutor.montarTreino(aluno, objetivo, exercicioLista);
                                                        System.out.println("Montagem de treino concluída, segue abaixo a nova ficha de treino do aluno: ");
                                                    } catch (IllegalArgumentException e) {
                                                        System.out.println(e.getMessage());
                                                    }
                                                    for (Exercicio e : exercicioLista) {
                                                        System.out.println(e.toString());
                                                    }
                                                    break;
                                                }
                                                case 0: {
                                                    montagem = false;
                                                    continuar = false;
                                                    break;
                                                }
                                                case ENTRADA_INVALIDA: {
                                                    System.out.println("Erro: utilize apenas números.");
                                                    break;
                                                }
                                                default: {
                                                    System.out.println("Erro: opção inválida.");
                                                    break;
                                                }
                                            }
                                        } while (montagem);
                                    } while(!objetivoOk);
                                    break;
                                }
                                case 9: {
                                    break;
                                }
                                case 0: {
                                    System.out.println("- O Instrutor " + instrutor.getNome() + ", cancelou a montagem de treino do aluno " + aluno.getNome());
                                    continuar = false;
                                    break;
                                }
                                case ENTRADA_INVALIDA: {
                                    System.out.println("Erro: utilize apenas números.");
                                    break;
                                }
                                default: {
                                    System.out.println("Erro: opção inválida.");
                                    break;
                                }
                            }
                        } catch (InstrutorNaoEncontradoException | AlunoNaoEncontradoException e) {
                            continuar = false;
                            System.out.println(e.getMessage());
                        }
                    } while(continuar);
                    break;
                }
                case 0: {
                    break;
                }
                case ENTRADA_INVALIDA: {
                    System.out.println("Erro: utilize apenas números.");
                    break;
                }
                default: {
                    System.out.println("Erro: opção inválida.");
                    break;
                }
            }
        } while(i != 0);
    }
    public static void menuCheck(Academia academia, Scanner scanner) {
        int i;
        do {
            System.out.println("========== " + academia.getNome() + " - Check-in/Out ==========");
            System.out.println("1. Fazer check-in");
            System.out.println("2. Fazer check-out");
            System.out.println("3. Listar alunos presentes");
            System.out.println("0. Voltar");
            i = lerInt(scanner);
            switch (i) {
                case 1: {
                    System.out.println("Digite o CPF do aluno: ");
                    String cpf = scanner.nextLine();
                    try {
                        Aluno aluno = academia.buscarAluno(cpf);
                        aluno.fazerCheckin(academia);
                        System.out.println("- " + aluno.getNome() + " check-in sucedido.");
                    } catch (CheckInJaRealizadoException | AlunoNaoEncontradoException | PlanoCanceladoException | PagamentoAtrasadoException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 2: {
                    System.out.println("Digite o CPF do aluno: ");
                    String cpf = scanner.nextLine();
                    try {
                        Aluno aluno = academia.buscarAluno(cpf);
                        aluno.fazerCheckout(academia);
                        System.out.println("- " + aluno.getNome() + " check-out sucedido.");
                    } catch (AlunoNaoEncontradoException | AlunoNaoPresenteException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 3: {
                    System.out.println(academia.listarPresentes());
                    break;
                }
                case 0: {
                    break;
                }
                case ENTRADA_INVALIDA: {
                    System.out.println("Erro: utilize apenas números.");
                    break;
                }
                default: {
                    System.out.println("Erro: opção inválida.");
                    break;
                }
            }
        } while(i != 0);
    }
    public static void menuInadimplentes(Academia academia, Scanner scanner) {
        int opcao;
        do {
            System.out.println("========== " + academia.getNome() + " - Inadimplência ==========");
            System.out.println("1. Listar inadimplentes");
            System.out.println("2. Remover inadimplentes");
            System.out.println("0. Voltar");
            opcao = lerInt(scanner);
            switch (opcao) {
                case 1: {
                    try {
                        System.out.println(academia.listarInadimplentes());
                    } catch (SemInadimplentesException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 2: {
                    try {
                        System.out.println(academia.removerInadimplentes());
                    } catch (SemInadimplentesException | IOException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 0: {
                    break;
                }
                case ENTRADA_INVALIDA: {
                    System.out.println("Erro: utilize apenas números.");
                    break;
                }
                default: {
                    System.out.println("Erro: opção inválida.");
                    break;
                }
            }
        } while (opcao != 0);
    }

    public static int lerInt(Scanner scanner) {
        int i;
        try {
            i = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            i = ENTRADA_INVALIDA;
        }
        return i;
    }
}
