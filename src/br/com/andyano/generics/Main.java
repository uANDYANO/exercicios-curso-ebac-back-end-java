package br.com.andyano.generics;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Lista genérica de Carros
        List<Carro> listaDeCarros = new ArrayList<>();

        // Adicionando diferentes tipos de carros
        listaDeCarros.add(new Honda("Fit"));
        listaDeCarros.add(new Civic("Sport"));
        listaDeCarros.add(new Honda("HR-V"));

        // Percorrendo lista
        for (Carro carro : listaDeCarros) {
            carro.exibirInfo();
        }
    }
}
