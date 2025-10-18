package br.com.andyano.domain;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Carro entity
 * - ManyToOne with Marca
 * - ManyToMany with Acessorio
 * @author anderson.salviano
 */
@Entity
@Table(name = "tb_carro")
public class Carro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String modelo;

    @Column(nullable = false)
    private Integer ano;

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private Marca marca;

    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinTable(name = "tb_carro_acessorio",
        joinColumns = @JoinColumn(name = "carro_id"),
        inverseJoinColumns = @JoinColumn(name = "acessorio_id")
    )
    private Set<Acessorio> acessorios = new HashSet<>();

    public Carro() {}

    public Carro(String modelo, Integer ano, Marca marca) {
        this.modelo = modelo;
        this.ano = ano;
        this.marca = marca;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }

    public Marca getMarca() { return marca; }
    public void setMarca(Marca marca) { this.marca = marca; }

    public Set<Acessorio> getAcessorios() { return acessorios; }
    public void setAcessorios(Set<Acessorio> acessorios) { this.acessorios = acessorios; }

    public void adicionarAcessorio(Acessorio a) {
        this.acessorios.add(a);
        a.getCarros().add(this);
    }

    public void removerAcessorio(Acessorio a) {
        this.acessorios.remove(a);
        a.getCarros().remove(this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Carro)) return false;
        Carro carro = (Carro) o;
        return Objects.equals(id, carro.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Carro{id=" + id + ", modelo='" + modelo + "', ano=" + ano + ", marca=" + (marca!=null?marca.getNome():null) + "}";
    }
}
