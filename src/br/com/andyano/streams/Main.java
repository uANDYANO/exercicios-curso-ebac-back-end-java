package br.com.andyano.streams;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Pessoa> pessoas = new ArrayList<>();

        System.out.println("Digite nome e sexo separados por vírgula (ex: Ana-F, João-M).");
        System.out.println("Digite 'sair' para encerrar.");

        // Entrada de dados
        while (true) {
            System.out.print("Entrada: ");
            String entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("sair")) break;

            // Divide cada par nome-sexo por vírgula
            String[] dados = entrada.split(",");
            for (String dado : dados) {
                String[] partes = dado.split("-");
                if (partes.length == 2) {
                    String nome = partes[0].trim();
                    String sexo = partes[1].trim().toUpperCase();
                    pessoas.add(new Pessoa(nome, sexo));
                }
            }
        }

        // Exibe todos
        System.out.println("\nLista completa:");
        pessoas.forEach(System.out::println);

        // Filtra somente mulheres usando lambda e Stream
        List<Pessoa> mulheres = pessoas.stream()
                .filter(p -> p.getSexo().equalsIgnoreCase("F"))
                .collect(Collectors.toList());

        // Exibe resultado
        System.out.println("\nLista apenas de mulheres:");
        mulheres.forEach(p -> System.out.println(p.getNome()));

        scanner.close();
    }
}
