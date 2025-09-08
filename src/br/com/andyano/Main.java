package br.com.andyano;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ===============================
        // PARTE 1 - Lista ordenada
        // ===============================
        System.out.println("=== Parte 1: Lista de nomes ===");
        System.out.println("Digite nomes separados por vírgula:");
        String entradaNomes = scanner.nextLine();

        // Quebrar entrada pelos "," e remover espaços extras
        String[] nomesArray = entradaNomes.split(",");
        List<String> nomes = new ArrayList<>();
        for (String nome : nomesArray) {
            nomes.add(nome.trim());
        }

        // Ordenar em ordem alfabética
        Collections.sort(nomes);

        System.out.println("\n--- Nomes em ordem alfabética ---");
        for (String n : nomes) {
            System.out.println(n);
        }

        // ===============================
        // PARTE 2 - Separar por sexo
        // ===============================
        System.out.println("\n=== Parte 2: Cadastro de pessoas com sexo ===");

        List<String> grupoMasculino = new ArrayList<>();
        List<String> grupoFeminino = new ArrayList<>();

        String continuar;
        do {
            System.out.print("Digite no formato 'Nome - M' ou 'Nome - F': ");
            String entrada = scanner.nextLine();

            String[] dados = entrada.split("-");
            if (dados.length == 2) {
                String nome = dados[0].trim();
                String sexo = dados[1].trim().toUpperCase();

                if (sexo.equals("M")) {
                    grupoMasculino.add(nome);
                } else if (sexo.equals("F")) {
                    grupoFeminino.add(nome);
                } else {
                    System.out.println("⚠ Sexo inválido. Digite M ou F.");
                }
            } else {
                System.out.println("⚠ Formato inválido! Use 'Nome - M' ou 'Nome - F'.");
            }

            System.out.print("Deseja cadastrar outra pessoa? (S/N): ");
            continuar = scanner.nextLine().trim().toUpperCase();
        } while (continuar.equals("S"));

        // Exibir os grupos
        System.out.println("\n--- Grupo Masculino ---");
        for (String n : grupoMasculino) {
            System.out.println(n);
        }

        System.out.println("\n--- Grupo Feminino ---");
        for (String n : grupoFeminino) {
            System.out.println(n);
        }

        scanner.close();
    }
}
