/**
 * Classe que representa um cachorro.
 * Inclui atributos privados, métodos de acesso (get/set), e ações básicas como latir e comer.
 */
public class Cachorro {

    // Atributos privados
    private String nome;
    private String raca;
    private int idade;

    // ================== Métodos Getters e Setters ==================

    /**
     * Retorna o nome do cachorro.
     * @return nome do cachorro
     */
    public String getNome() {
        return nome;
    }

    /**
     * Define um novo nome para o cachorro.
     * @param nome novo nome
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Retorna a raça do cachorro.
     * @return raça do cachorro
     */
    public String getRaca() {
        return raca;
    }

    /**
     * Define uma nova raça para o cachorro.
     * @param raca nova raça
     */
    public void setRaca(String raca) {
        this.raca = raca;
    }

    /**
     * Retorna a idade do cachorro.
     * @return idade do cachorro
     */
    public int getIdade() {
        return idade;
    }

    /**
     * Define uma nova idade para o cachorro.
     * @param idade nova idade
     */
    public void setIdade(int idade) {
        this.idade = idade;
    }

    // ================== Métodos de ação ==================

    /**
     * Faz o cachorro latir.
     */
    public void latir() {
        System.out.println(nome + " está latindo: Au Au!");
    }

    /**
     * Faz o cachorro comer.
     */
    public void comer() {
        System.out.println(nome + " está comendo ração.");
    }
}
