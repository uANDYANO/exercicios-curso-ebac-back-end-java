package br.com.andyano.factory;

public class MotorPopular implements Motor {
    @Override
    public void exibirPotencia() {
        System.out.println("Motor 1.0 Flex - baixo consumo.");
    }
}
