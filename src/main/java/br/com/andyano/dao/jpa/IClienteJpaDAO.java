package main.java.br.com.andyano.dao.jpa;


import main.java.br.com.andyano.dao.generic.jpa.IGenericJapDAO;
import main.java.br.com.andyano.domain.jpa.Persistente;

public interface IClienteJpaDAO<T extends Persistente> extends IGenericJapDAO<T, Long> {

}
