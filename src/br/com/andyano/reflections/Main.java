package br.com.andyano.reflections;

public class Main {
    public static void main(String[] args) {
        // Recuperando a anotação em tempo de execução
        if (Cliente.class.isAnnotationPresent(Tabela.class)) {
            Tabela tabela = Cliente.class.getAnnotation(Tabela.class);
            System.out.println("Nome da tabela associada: " + tabela.value());
        } else {
            System.out.println("A classe Cliente não possui anotação @Tabela.");
        }
    }
}
