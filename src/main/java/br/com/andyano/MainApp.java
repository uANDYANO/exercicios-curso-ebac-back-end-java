package br.com.andyano;

import br.com.andyano.domain.Acessorio;
import br.com.andyano.domain.Carro;
import br.com.andyano.domain.Marca;
import br.com.andyano.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {
    public static void main(String[] args) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Marca m1 = new Marca("MarcaX", "Brasil");
            Marca m2 = new Marca("MarcaY", "Alemanha");

            Acessorio a1 = new Acessorio("Ar Condicionado", "Climatiza o carro");
            Acessorio a2 = new Acessorio("Sensor de Estacionamento", "Auxilia manobras");
            Acessorio a3 = new Acessorio("Bancos de Couro", "Estofamento premium");

            Carro c1 = new Carro("Modelo A", 2022, m1);
            c1.getAcessorios().add(a1);
            c1.getAcessorios().add(a2);

            Carro c2 = new Carro("Modelo B", 2023, m2);
            c2.getAcessorios().add(a2);
            c2.getAcessorios().add(a3);

            // Persist (cascade will persist accessories if needed)
            session.persist(m1);
            session.persist(m2);
            session.persist(a1);
            session.persist(a2);
            session.persist(a3);

            session.persist(c1);
            session.persist(c2);

            tx.commit();

            System.out.println("Dados inseridos com sucesso!");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
