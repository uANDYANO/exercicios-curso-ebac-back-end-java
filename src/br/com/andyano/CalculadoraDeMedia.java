package br.com.andyano;

import java.util.Scanner;

public class CalculadoraDeMedia {

    // Método para calcular a média de quatro notas
    public static double calcularMedia(double n1, double n2, double n3, double n4) {
        return (n1 + n2 + n3 + n4) / 4;
    }

    // Método para determinar a situação do aluno com base na média
    public static String verificarSituacao(double media) {
        if (media >= 7.0) {
            return "Aprovado!";
        } else if (media >= 5.0) {
            return "Recuperação.";
        } else {
            return "Reprovado.";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continuar;

        do {
            // Lê o nome do aluno
            System.out.print("Digite o nome do aluno: ");
            String nome = scanner.nextLine();

            // Lê as 4 notas
            System.out.print("Digite a primeira nota: ");
            double nota1 = scanner.nextDouble();

            System.out.print("Digite a segunda nota: ");
            double nota2 = scanner.nextDouble();

            System.out.print("Digite a terceira nota: ");
            double nota3 = scanner.nextDouble();

            System.out.print("Digite a quarta nota: ");
            double nota4 = scanner.nextDouble();

            // Limpa o buffer do Scanner (para ler a próxima linha corretamente)
            scanner.nextLine();

            // Calcula a média
            double media = calcularMedia(nota1, nota2, nota3, nota4);
            String situacao = verificarSituacao(media);

            // Exibe os resultados
            System.out.println("\n===== Resultado do Aluno =====");
            System.out.println("Nome: " + nome);
            System.out.println("Notas: " + nota1 + ", " + nota2 + ", " + nota3 + ", " + nota4);
            System.out.println("Média final: " + media);
            System.out.println("Situação: " + situacao);
            System.out.println("==============================\n");

            // Pergunta se deseja repetir
            System.out.print("Deseja calcular a média de outro aluno? (s/n): ");
            continuar = scanner.nextLine().toLowerCase();

        } while (continuar.equals("s"));

        System.out.println("Programa encerrado.");
        scanner.close();
    }
}
