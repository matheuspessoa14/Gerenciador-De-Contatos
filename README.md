# 📇 Gerenciador de Contatos – Java Swing + MariaDB

Aplicação desktop desenvolvida em **Java** para gerenciar contatos, utilizando interface gráfica em **Swing** e persistência de dados em **MariaDB/MySQL** através de **JDBC**, seguindo o padrão **DAO**.

---

## 🖼️ Visão Geral

Desenvolvido como projeto acadêmico para a disciplina de Programação (ADS), este sistema demonstra:

- **Programação Orientada a Objetos (POO)**
- **Interface gráfica com Java Swing**
- **Conexão com banco usando JDBC**
- **Arquitetura organizada com DAO**
- **CRUD completo integrado ao banco**

A aplicação foi estruturada para ser funcional, simples e fiel às boas práticas da linguagem.

---

## 🚀 Funcionalidades

### ✔ CRUD Completo
- Cadastro de contatos  
- Listagem de todos os registros  
- Busca por ID  
- Busca por letra inicial do nome  
- Alteração com pré-visualização dos dados  
- Remoção com confirmação  

### ✔ Interface amigável
- Sistema organizado com **JTabbedPane**
- Feedback ao usuário via **JOptionPane**
- Campos de entrada simples e diretos

### ✔ Integração com banco
- Persistência via **JDBC**
- SQL preparado para evitar erros e inconsistências
- Tratamento de exceções (SQLException)

---

## 📚 Tecnologias Utilizadas

- **Java 8+**
- **Swing (GUI Desktop)**
- **JDBC (MySQL Connector)**
- **MariaDB / MySQL (XAMPP)**
- **Padrão DAO**
- **Eclipse IDE**

---

## 🧠 Aprendizados Técnicos Aplicados

- Implementação real de CRUD integrado ao banco  
- Separação do projeto em camadas: *model*, *dao* e *view*
- Manipulação de `Connection`, `PreparedStatement` e `ResultSet`
- Desenvolvimento de GUI com abas usando **JTabbedPane**
- Boas práticas de modularização e reuso de código
- Tratamento seguro de erros com feedback ao usuário

---

## 🗃 Banco de Dados

**Tabela utilizada:**

```sql
CREATE TABLE contatos (
  id BIGINT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(255),
  email VARCHAR(255),
  endereco VARCHAR(255),
  PRIMARY KEY (id)
);
```
---
## 📈 Possíveis Melhorias Futuras

- **Exportação para CSV ou PDF)**
- **Filtros avançados (nome, email, ordem alfabética)g**
- **Melhor experiência visual (layout + estilização)**

---

## 👨‍🏫 Créditos

- Projeto acadêmico desenvolvido para a disciplina de Programação II – ADS
- Professor orientador: Clayton Chagas
- Desenvolvido por Matheus Pessoa 
