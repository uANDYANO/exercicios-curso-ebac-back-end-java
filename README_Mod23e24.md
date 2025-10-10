# 📘 **Exercício – Módulos 23 e 24: DAO, Service e Testes Unitários com JUnit**

<div align="center">

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk)
![JUnit](https://img.shields.io/badge/Test-JUnit%204-red?style=for-the-badge&logo=java)
![Status](https://img.shields.io/badge/Status-Concluído-brightgreen?style=for-the-badge)

</div>

## 🚀 **Descrição**

Este projeto foi desenvolvido como parte dos **Módulos 23 e 24** do curso de **Back-End Java**, com o objetivo de aplicar os conceitos de:
- **DAO Pattern (Data Access Object)**
- **Injeção de dependências**
- **Camada de serviço (`Service`)**
- **Testes unitários com JUnit**

O sistema simula operações de **contratos** utilizando duas implementações de DAO:
- Uma implementação **real** (`ContratoDao`) que lança exceções simulando falha de conexão com banco.
- Uma implementação **mock** (`ContratoDaoMock`) que mantém dados em memória.

---

## 🧩 **Estrutura do Projeto**

```
src/
├── dao/
│   ├── IContratoDao.java           # Interface de acesso a dados
│   ├── ContratoDao.java            # Implementação que simula banco de dados
│   └── mocks/
│       └── ContratoDaoMock.java    # Implementação mock (em memória)
│
├── service/
│   ├── IContratoService.java       # Interface da camada de serviço
│   └── ContratoService.java        # Implementação da lógica de negócio
│
└── test/
    └── ContratoServiceTest.java    # Testes unitários (JUnit 4)
```

---

## ⚙️ **Funcionalidades**

| Camada | Método | Descrição | Implementação |
|--------|---------|-----------|----------------|
| **DAO** | `salvar()` | Simula persistência de um contrato | Mock altera estado, DAO real lança exceção |
| | `buscar()` | Retorna o estado atual do contrato | Mock retorna string atual, DAO real lança exceção |
| | `atualizar()` | Atualiza o contrato existente | Mock altera para "atualizado" |
| | `excluir()` | Remove o contrato | Mock altera para "excluido" |
| **Service** | Encapsula a lógica do DAO e retorna `"Sucesso"` quando operação bem-sucedida | |

---

## 🧪 **Testes Unitários**

A classe `ContratoServiceTest` valida o comportamento dos métodos com e sem mock:

| Método de Teste | Cenário | Resultado Esperado |
|------------------|----------|--------------------|
| `salvarTest()` | Usando `ContratoDaoMock` | Retorna `"Sucesso"` |
| `esperadoErroNoSalvarComBancoDeDadosTest()` | Usando `ContratoDao` | Lança `UnsupportedOperationException` |
| `buscarTest()` | Após salvar com mock | Retorna `"salvo"` |
| `atualizarTest()` | Após salvar com mock | Retorna `"Sucesso"` e estado `"atualizado"` |
| `excluirTest()` | Após salvar com mock | Retorna `"Sucesso"` e estado `"excluido"` |
| `esperadoErroNo...ComBancoDeDadosTest()` | Com DAO real | Lança exceção simulando falha no banco |

---

## 🧰 **Tecnologias Utilizadas**

| Tecnologia | Função |
|-------------|--------|
| ☕ **Java 17** | Linguagem principal |
| 🧩 **DAO Pattern** | Camada de abstração de persistência |
| 🧠 **Service Layer** | Lógica de negócio e regras de validação |
| 🧪 **JUnit 4** | Testes automatizados |

---

## 🧭 **Como Executar**

1. **Pré-requisitos:**
   - JDK 17+
   - IDE (IntelliJ, Eclipse, NetBeans)
   - Biblioteca JUnit 4 (já configurada)

2. **Executar os testes:**
   - Localize `ContratoServiceTest.java`
   - Clique com o botão direito → **Run 'ContratoServiceTest'**
   - Todos os testes devem ficar ✅ **verdes**

---

## ✍️ **Autor**

Desenvolvido por **Anderson Salviano**  
📧 *andyanodev@gmail.com*  
💼 *Módulo 23 e 24 - Curso Back-End Java*

---

## 📄 **Licença**

Este projeto é apenas para fins educacionais e faz parte das atividades práticas do curso de **Back-End Java**.

---

<div align="center">

⭐ *“A melhor forma de aprender é praticar.”*

</div>
