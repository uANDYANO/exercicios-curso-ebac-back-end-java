package br.com.andyano.factory;

public class FabricaCarroPopular implements FabricaDeCarro {
    @Override
    public Carro criarCarro() {
        return new CarroPopular();
    }

    @Override
    public Motor criarMotor() {
        return new MotorPopular();
    }
}
