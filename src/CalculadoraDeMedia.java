public class CalculadoraDeMedia {
    public static void main(String[] args) {
        // Declaração das notas
        double nota1 = 8.5;
        double nota2 = 7.0;
        double nota3 = 6.5;
        double nota4 = 9.0;

        // Cálculo da média
        double media = (nota1 + nota2 + nota3 + nota4) / 4;

        // Exibindo as notas
        System.out.println("Notas informadas:");
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Nota 3: " + nota3);
        System.out.println("Nota 4: " + nota4);
        System.out.println("-----------------------------");

        // Exibindo a média
        System.out.println("Média final: " + media);

        // Verificação de aprovação
        if (media >= 7.0) {
            System.out.println("Situação: Aprovado!");
        } else {
            System.out.println("Situação: Reprovado.");
        }
    }
}
