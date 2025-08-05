package br.com.andyano;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GrupoSexo {
    public static void main(String[] args) {
        // Criando um objeto Scanner para ler entradas do usuário via console
        Scanner scanner = new Scanner(System.in);

        // Criando duas listas para armazenar os nomes por sexo
        List<String> grupoMasculino = new ArrayList<>();
        List<String> grupoFeminino = new ArrayList<>();

        String continuar; // Variável para controlar o loop de repetição

        // Início do loop que continuará até o usuário digitar "N"
        do {
            // Solicita o nome da pessoa
            System.out.print("Digite o nome: ");
            String nome = scanner.nextLine(); // Lê o nome

            // Solicita o sexo da pessoa (esperado "M" ou "F")
            System.out.print("Digite o sexo (M/F): ");
            String sexo = scanner.nextLine().trim().toUpperCase();
            // .trim() remove espaços extras, .toUpperCase() garante letra maiúscula

            // Verifica se o sexo é masculino ou feminino e adiciona à lista correspondente
            if (sexo.equals("M")) {
                grupoMasculino.add(nome); // Adiciona ao grupo masculino
            } else if (sexo.equals("F")) {
                grupoFeminino.add(nome); // Adiciona ao grupo feminino
            } else {
                // Caso o sexo informado não seja "M" ou "F", exibe mensagem de erro
                System.out.println("Sexo inválido. Use 'M' para masculino ou 'F' para feminino.");
            }

            // Pergunta se o usuário deseja adicionar outra pessoa
            System.out.print("Deseja adicionar outra pessoa? (S/N): ");
            continuar = scanner.nextLine().trim().toUpperCase(); // Lê a resposta do usuário

        } while (continuar.equals("S")); // Repete o loop enquanto a resposta for "S"

        // Exibe todos os nomes do grupo masculino
        System.out.println("\n--- Grupo Masculino ---");
        for (String nome : grupoMasculino) {
            System.out.println(nome);
        }

        // Exibe todos os nomes do grupo feminino
        System.out.println("\n--- Grupo Feminino ---");
        for (String nome : grupoFeminino) {
            System.out.println(nome);
        }

        // Fecha o scanner para liberar o recurso
        scanner.close();
    }
}
