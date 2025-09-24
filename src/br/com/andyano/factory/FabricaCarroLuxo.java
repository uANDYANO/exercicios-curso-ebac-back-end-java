package br.com.andyano.factory;

public class FabricaCarroLuxo implements FabricaDeCarro {
    @Override
    public Carro criarCarro() {
        return new CarroLuxo();
    }

    @Override
    public Motor criarMotor() {
        return new MotorLuxo();
    }
}
