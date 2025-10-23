package br.com.andyano.service;

import br.com.andyano.domain.Chamado;
import br.com.andyano.repository.ChamadoRepository;

import java.util.List;

public class ChamadoService {

    private final ChamadoRepository repo = new ChamadoRepository();

    public Chamado salvar(Chamado c) {
        if (c.getTitulo() == null || c.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("Título é obrigatório");
        }
        return repo.salvar(c);
    }

    public List<Chamado> listar() { return repo.listarTodos(); }

    public Chamado atualizar(Chamado c) { return repo.atualizar(c); }

    public void deletar(Long id) { repo.deletar(id); }

    public Chamado buscarPorId(Long id) { return repo.buscarPorId(id); }
}
