# 🧩 Projeto Hibernate - Módulo 32  

<div align="center">

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)
![Hibernate](https://img.shields.io/badge/Hibernate-ORM%206.4.1.Final-red?style=for-the-badge&logo=hibernate)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue?style=for-the-badge&logo=postgresql)
![Status](https://img.shields.io/badge/Status-Concluído-brightgreen?style=for-the-badge)

</div>

---

## 🎯 **Objetivo**
Este projeto foi desenvolvido como parte do **Módulo 32** do curso de *Backend Java com Banco de Dados*.  
O objetivo foi **configurar o Hibernate** com o banco de dados **PostgreSQL** e realizar o **mapeamento da entidade `Produto` via JPA**, aplicando o padrão **DAO (Data Access Object)** para manipular os dados de forma organizada.

---

## ⚙️ **Tecnologias Utilizadas**
| Tecnologia | Descrição |
|-------------|------------|
| ☕ **Java 17** | Linguagem principal |
| 🗃️ **Hibernate ORM 6.4.1.Final** | Framework de mapeamento objeto-relacional (JPA) |
| 🐘 **PostgreSQL 15** | Banco de dados relacional |
| 🧩 **Maven** | Gerenciador de dependências |
| 🧠 **DAO Pattern** | Padrão de acesso a dados com separação de camadas |

---

## 🧱 **Estrutura do Projeto**
```
src/
 ├── main/java/br/com/andyano/
 │    ├── domain/
 │    │     └── Produto.java
 │    ├── dao/
 │    │     ├── IProdutoDAO.java
 │    │     └── ProdutoDAO.java
 │    └── util/
 │          └── HibernateUtil.java
 │
 ├── main/resources/
 │    └── hibernate.cfg.xml
 │
 └── test/java/br/com/andyano/
      └── ProdutoDAOTest.java
```

---

## 🧩 **Entidade Produto**
A classe `Produto` é uma entidade JPA mapeada com a tabela `tb_produto`.  

```java
@Entity
@Table(name = "tb_produto")
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false)
    private Double preco;

    @Column(length = 50)
    private String categoria;
}
```

---

## 💾 **Padrão DAO**
O padrão DAO foi utilizado para encapsular o acesso ao banco de dados, tornando o código mais limpo e fácil de manter.

### Interface
```java
public interface IProdutoDAO {
    void salvar(Produto produto);
    Produto buscarPorId(Long id);
    List<Produto> listarTodos();
    void atualizar(Produto produto);
    void deletar(Long id);
}
```

### Implementação
```java
public class ProdutoDAO implements IProdutoDAO {
    // Implementação dos métodos CRUD usando Session do Hibernate
}
```

---

## 🧠 **Configuração do Hibernate**
Arquivo: `hibernate.cfg.xml`

```xml
<hibernate-configuration>
    <session-factory>
        <property name="hibernate.connection.driver_class">org.postgresql.Driver</property>
        <property name="hibernate.connection.url">jdbc:postgresql://localhost:5432/exercicioMod32</property>
        <property name="hibernate.connection.username">postgres</property>
        <property name="hibernate.connection.password">sua_senha</property>
        <property name="hibernate.dialect">org.hibernate.dialect.PostgreSQLDialect</property>
        <property name="hibernate.hbm2ddl.auto">update</property>
        <property name="hibernate.show_sql">true</property>
        <mapping class="br.com.andyano.domain.Produto"/>
    </session-factory>
</hibernate-configuration>
```

---

## 🧪 **Teste de Funcionalidade**
Classe: `ProdutoDAOTest.java`

```java
Produto p1 = new Produto("Teclado Mecânico", 250.0, "Periféricos");
dao.salvar(p1);
Produto p2 = dao.buscarPorId(p1.getId());
p2.setPreco(230.0);
dao.atualizar(p2);
dao.listarTodos().forEach(System.out::println);
dao.deletar(p2.getId());
```

---

## 🧾 **Saída esperada (console)**
```
Hibernate: create table tb_produto (...)
Hibernate: insert into tb_produto (...)
Hibernate: select ... from tb_produto ...
Produto encontrado: Produto [id=1, nome=Teclado Mecânico, preco=250.0, categoria=Periféricos]
Hibernate: update tb_produto set ...
Hibernate: delete from tb_produto where id=?
Produto deletado com sucesso!
```

✅ **Exit code: 0** — execução bem-sucedida e sem erros.

---

## 📚 **Conclusão**
O projeto atendeu a todos os requisitos do módulo:
- ✅ Mapeamento JPA/Hibernate configurado corretamente  
- ✅ Criação automática da tabela no PostgreSQL  
- ✅ Padrão DAO aplicado com sucesso  
- ✅ CRUD completo testado e funcional  

---

<div align="center">
  <strong>Autor:</strong> Anderson Salviano  
  <br>
  <em>Backend Java - Módulo 32</em>
</div>
