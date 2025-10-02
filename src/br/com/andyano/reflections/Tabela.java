package br.com.andyano.reflections;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

// A anotação ficará disponível em tempo de execução
@Retention(RetentionPolicy.RUNTIME)
// A anotação só pode ser usada em classes
@Target(ElementType.TYPE)
public @interface Tabela {
    String value(); // valor único -> nome da tabela
}
