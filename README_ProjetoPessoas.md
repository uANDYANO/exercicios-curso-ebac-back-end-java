# 👩‍💻 Projeto Pessoas

## 📘 Descrição
Este projeto foi desenvolvido em **Java 17** com **Maven** e demonstra o uso de **Streams**, **Expressões Lambda** e **Testes Unitários com JUnit 5**.  
O objetivo é praticar os conceitos de **programação funcional** e **testes automatizados**, filtrando uma lista de pessoas e validando o comportamento por meio de um teste unitário.

---

## 🚀 Tecnologias Utilizadas
| Tecnologia | Função |
|-------------|---------|
| ☕ **Java 17** | Linguagem principal |
| 🧩 **Maven** | Gerenciador de dependências |
| 🧪 **JUnit 5** | Framework de testes automatizados |
| 💡 **Lambda & Streams** | Manipulação funcional de coleções |

---

## 🧱 Estrutura do Projeto
```
ProjetoPessoas/
 ├── pom.xml
 ├── src/
 │   ├── main/java/br/com/andyano/pessoas/
 │   │   ├── Pessoa.java
 │   │   └── FiltroPessoas.java
 │   └── test/java/br/com/andyano/pessoas/
 │       └── FiltroPessoasTest.java
```

---

## 📄 Arquivos Principais

### `Pessoa.java`
Representa uma pessoa com nome e sexo.

```java
public class Pessoa {
    private String nome;
    private String sexo;
}
```

### `FiltroPessoas.java`
Contém o método responsável por filtrar apenas as mulheres da lista usando **Stream e Lambda**.

```java
public static List<Pessoa> filtrarMulheres(List<Pessoa> pessoas) {
    return pessoas.stream()
            .filter(p -> p.getSexo().equalsIgnoreCase("F"))
            .collect(Collectors.toList());
}
```

### `FiltroPessoasTest.java`
Classe de teste automatizado que valida se o método realmente retorna apenas mulheres.

```java
@Test
public void deveFiltrarSomenteMulheres() {
    List<Pessoa> pessoas = Arrays.asList(
        new Pessoa("Ana", "F"),
        new Pessoa("João", "M"),
        new Pessoa("Carla", "F")
    );
    List<Pessoa> mulheres = FiltroPessoas.filtrarMulheres(pessoas);
    Assertions.assertEquals(2, mulheres.size());
    Assertions.assertTrue(mulheres.stream().allMatch(p -> p.getSexo().equalsIgnoreCase("F")));
}
```

---

## ⚙️ Como Executar

### 1️⃣ Importar o projeto
Abra o IntelliJ IDEA → **File > Open** → selecione a pasta `ProjetoPessoas`  
O IntelliJ reconhecerá automaticamente o projeto Maven e baixará as dependências do JUnit.

### 2️⃣ Rodar o teste
- Vá até a classe `FiltroPessoasTest.java`
- Clique em ▶️ **Run 'FiltroPessoasTest'**

O resultado deverá mostrar o teste **verde (✅ Passed)**, indicando sucesso.

---

## 🧠 Conceitos Envolvidos
- Uso de **Streams** e **Lambdas** para manipular coleções de forma funcional.
- Criação de testes unitários com **JUnit 5** para validar comportamentos específicos.
- Organização de projeto com **Maven** e boas práticas de estrutura de pacotes.

---

## 👤 Autor
**Anderson Salviano**  
Desenvolvido como parte dos exercícios dos módulos 23 e 24 do curso de **Back-End Java**.

---

📅 *Ano: 2025*
