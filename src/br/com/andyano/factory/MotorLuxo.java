package br.com.andyano.factory;

public class MotorLuxo implements Motor {
    @Override
    public void exibirPotencia() {
        System.out.println("Motor V8 Turbo - alta performance.");
    }
}
