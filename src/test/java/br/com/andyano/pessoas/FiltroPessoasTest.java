package br.com.andyano.pessoas;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Arrays;

public class FiltroPessoasTest {

    @Test
    public void deveFiltrarSomenteMulheres() {
        List<Pessoa> pessoas = Arrays.asList(
                new Pessoa("Ana", "F"),
                new Pessoa("João", "M"),
                new Pessoa("Carla", "F")
        );

        List<Pessoa> mulheres = FiltroPessoas.filtrarMulheres(pessoas);

        Assertions.assertEquals(2, mulheres.size());
        Assertions.assertTrue(mulheres.stream().allMatch(p -> p.getSexo().equalsIgnoreCase("F")));
    }
}
