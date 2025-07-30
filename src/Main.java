public class Main {
    public static void main(String[] args) {
        // Criando um novo cachorro
        Cachorro cachorro = new Cachorro();

        // Definindo os dados usando setters
        cachorro.setNome("Rex");
        cachorro.setRaca("Labrador");
        cachorro.setIdade(3);

        // Exibindo os dados usando getters
        System.out.println("Nome: " + cachorro.getNome());
        System.out.println("Raça: " + cachorro.getRaca());
        System.out.println("Idade: " + cachorro.getIdade() + " anos");

        // Fazendo o cachorro executar ações
        cachorro.latir();
        cachorro.comer();
    }
}
