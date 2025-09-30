package br.com.andyano.generics;

public class Civic extends Carro {
    public Civic(String modelo) {
        super(modelo);
    }

    @Override
    public void exibirInfo() {
        System.out.println("Carro Civic: " + getModelo());
    }
}
