package br.com.andyano.factory;

public class Main {
    public static void main(String[] args) {
        // Cliente escolhe fábrica de Carro Popular
        FabricaDeCarro fabricaPopular = new FabricaCarroPopular();
        Carro carro1 = fabricaPopular.criarCarro();
        Motor motor1 = fabricaPopular.criarMotor();
        carro1.exibirInfo();
        motor1.exibirPotencia();

        System.out.println("--------------------------");

        // Cliente escolhe fábrica de Carro de Luxo
        FabricaDeCarro fabricaLuxo = new FabricaCarroLuxo();
        Carro carro2 = fabricaLuxo.criarCarro();
        Motor motor2 = fabricaLuxo.criarMotor();
        carro2.exibirInfo();
        motor2.exibirPotencia();
    }
}
