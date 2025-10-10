package dao.mocks;

import dao.IContratoDao;

public class ContratoDaoMock implements IContratoDao {

    private String data = "dados";

    @Override
    public void salvar() {
        this.data = "salvo";
    }

    @Override
    public String buscar() {
        return this.data;
    }

    @Override
    public void excluir() {
        this.data = "excluido";
    }

    @Override
    public void atualizar() {
        this.data = "atualizado";
    }
}
