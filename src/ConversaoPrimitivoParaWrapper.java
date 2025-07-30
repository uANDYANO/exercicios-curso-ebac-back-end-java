import java.util.Scanner;

public class ConversaoPrimitivoParaWrapper {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Lê um número inteiro do usuário (tipo primitivo)
        System.out.print("Digite um número inteiro: ");
        int numeroPrimitivo = scanner.nextInt();

        // Converte o tipo primitivo int para a classe wrapper Integer
        Integer numeroWrapper = Integer.valueOf(numeroPrimitivo);

        // Exibe os valores
        System.out.println("Valor primitivo: " + numeroPrimitivo);
        System.out.println("Valor wrapper: " + numeroWrapper);

        scanner.close();
    }
}
