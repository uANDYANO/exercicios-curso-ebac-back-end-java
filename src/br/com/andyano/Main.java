package br.com.andyano;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Listas para armazenar pessoas
        List<String> grupoMasculino = new ArrayList<>();
        List<String> grupoFeminino = new ArrayList<>();

        System.out.println("=== Cadastro de Pessoas ===");
        String continuar;

        do {
            System.out.print("Digite o nome: ");
            String nome = scanner.nextLine();

            System.out.print("Digite o sexo (M/F): ");
            String sexo = scanner.nextLine().trim().toUpperCase();

            if (sexo.equals("M")) {
                grupoMasculino.add(nome);
            } else if (sexo.equals("F")) {
                grupoFeminino.add(nome);
            } else {
                System.out.println("⚠ Sexo inválido. Use M ou F.");
            }

            System.out.print("Deseja cadastrar outra pessoa? (S/N): ");
            continuar = scanner.nextLine().trim().toUpperCase();
        } while (continuar.equals("S"));

        // Exibição dos grupos
        System.out.println("\n=== Grupo Masculino ===");
        for (String nome : grupoMasculino) {
            System.out.println(nome);
        }

        System.out.println("\n=== Grupo Feminino ===");
        for (String nome : grupoFeminino) {
            System.out.println(nome);
        }

        scanner.close();
    }
}
