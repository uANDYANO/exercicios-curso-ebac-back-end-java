package br.com.andyano;

public class Main {
    public static void main(String[] args) {
        PessoaFisica pf = new PessoaFisica("João da Silva", "joao@email.com", "123.456.789-00");
        PessoaJuridica pj = new PessoaJuridica("Empresa XYZ", "contato@xyz.com", "12.345.678/0001-99");

        System.out.println("=== Pessoa Física ===");
        pf.exibirDados();

        System.out.println("\n=== Pessoa Jurídica ===");
        pj.exibirDados();
    }
}
