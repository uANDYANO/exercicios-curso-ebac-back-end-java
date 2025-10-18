package br.com.andyano;

import br.com.andyano.dao.IProdutoDAO;
import br.com.andyano.dao.ProdutoDAO;
import br.com.andyano.domain.Produto;

public class ProdutoDAOTest {
    public static void main(String[] args) {
        IProdutoDAO dao = new ProdutoDAO();

        Produto p1 = new Produto("Teclado Mecânico", 250.0, "Periféricos");
        dao.salvar(p1);

        Produto p2 = dao.buscarPorId(p1.getId());
        System.out.println("Produto encontrado: " + p2);

        p2.setPreco(230.0);
        dao.atualizar(p2);

        dao.listarTodos().forEach(System.out::println);

        dao.deletar(p2.getId());
        System.out.println("Produto deletado com sucesso!");
    }
}
