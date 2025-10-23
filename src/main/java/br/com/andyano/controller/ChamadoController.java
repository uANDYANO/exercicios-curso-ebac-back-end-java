package br.com.andyano.controller;

import br.com.andyano.domain.Chamado;
import br.com.andyano.service.ChamadoService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

import java.io.Serializable;
import java.util.List;

@Named("chamadoController")
@SessionScoped
public class ChamadoController implements Serializable {

    private Chamado chamado = new Chamado();
    private final ChamadoService service = new ChamadoService();
    private List<Chamado> chamados;

    public String salvar() {
        try {
            service.salvar(chamado);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso", "Chamado salvo com sucesso"));
            chamado = new Chamado();
            chamados = service.listar();
            return "index?faces-redirect=true";
        } catch (Exception ex) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", ex.getMessage()));
            return null;
        }
    }

    public List<Chamado> getChamados() {
        if (chamados == null) chamados = service.listar();
        return chamados;
    }

    public void editar(Chamado c) { this.chamado = c; }

    public void deletar(Long id) {
        service.deletar(id);
        chamados = service.listar();
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso", "Chamado excluído"));
    }

    public Chamado getChamado() { return chamado; }
    public void setChamado(Chamado chamado) { this.chamado = chamado; }
}
