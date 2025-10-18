package br.com.andyano.domain;

import jakarta.persistence.*;
import java.util.Objects;
import java.util.Set;

/**
 * Acessorio entity
 * @author anderson.salviano
 */
@Entity
@Table(name = "tb_acessorio")
public class Acessorio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(length = 255)
    private String descricao;

    @ManyToMany(mappedBy = "acessorios")
    private Set<Carro> carros;

    public Acessorio() {}

    public Acessorio(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Set<Carro> getCarros() { return carros; }
    public void setCarros(Set<Carro> carros) { this.carros = carros; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Acessorio)) return false;
        Acessorio that = (Acessorio) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Acessorio{id=" + id + ", nome='" + nome + "'}";
    }
}
