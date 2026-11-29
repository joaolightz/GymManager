package br.com.gymmanager;

import br.com.gymmanager.exceptions.*;
import br.com.gymmanager.model.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        iniciarPrograma();
    }
    public static void iniciarPrograma() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("========== GymManager ==========");
        System.out.println("Digite o nome da academia: ");
        String nome = scanner.nextLine();
        Academia academia = new Academia(nome);
        abrirMenu(academia, scanner);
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
            }
        } while(i != 0);
    }
    public static void menuAlunos(Academia academia, Scanner scanner) {

    }
    public static void menuInstrutores(Academia academia, Scanner scanner) {

    }
    public static void menuCheck(Academia academia, Scanner scanner) {

    }
    public static void menuInadimplentes(Academia academia, Scanner scanner) {

    }
    public static int lerInt(Scanner scanner) {
        int i;
        try {
            i = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Erro: digite apenas números!");
            i = -1;
        }
        return i;
    }
}
