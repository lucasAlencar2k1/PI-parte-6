# MyStockSystem(mss) - Sistema de Controle de Estoque

## Status do projeto - Em desenvolvimento

## Tecnologias Utilizadas

* **Linguagem:** Java
* **Interface Gráfica:** Java Swing (componentes visuais e formulários)
* **Mapeamento Objeto-Relacional (ORM):** JPA / Hibernate
* **Gerenciamento de Dependências:** Maven
* **Banco de Dados:** MySQL (Persistence Unit `MyStockSystem-PU`)
---

## Desenvolvedores

* Lucas - lucasAlencar2k1

---

## Objetivo do software

Este é um sistema desktop desenvolvido em Java para o controle e gerenciamento de estoque, usuários e fornecedores. O projeto utiliza interface gráfica com **Java Swing** e persistência de dados utilizando a especificação **JPA (Jakarta Persistence)** com o framework **Hibernate**.

---

## Funcionalidades Implementadas

### 1. Autenticação e Controle de Acesso
* Tela de Login integrada com validação por `UsuarioService` e persistência por `UsuarioDAO`.
* Verificação de credenciais antes de liberar o acesso às telas operacionais do sistema.

### 2. Cadastro e Gerenciamento de Usuários
* Inclusão de novos operadores no sistema com definição de cargos (`role`).
* Listagem dinâmica em tempo real utilizando componentes de tabela.

### 3. Controle de Estoque (Produtos)
* Cadastro completo de produtos com Nome, Descrição, Quantidade, Preço (`BigDecimal`) e Data de Cadastro (`LocalDate`).
* Associação direta com fornecedores cadastrados através de componentes de seleção combinada (`JComboBox`).
* Listagem utilizando consultas JPQL

### 4. Gerenciamento de Fornecedores
* Mapeamento de dados corporativos (Nome da Empresa, CNPJ, Telefone, E-mail e Endereço).
* Vinculação com o produtos.

---

## Etapa 6

As regras de cadastro e autenticação foram separadas em `servicos`; as telas Swing e o esquema do banco foram mantidos.

- Abra o projeto Maven no NetBeans com JDK 21.
- Use o banco `mss` já existente ou importe o SQL original, caso ainda não exista. O script original apaga e recria tabelas; não o execute sobre dados que deseja preservar.
- Defina a variável de ambiente `MSS_DB_PASSWORD` com a senha local do MySQL (usuário `root`) e reabra o NetBeans. Não publique senhas reais no GitHub.
- Execute o projeto para abrir a tela de login. Para executar os testes sem acessar o banco, abra `PISENAC.java` e escolha Executar arquivo (Shift+F6).
- No cadastro de produto, informe a data no formato AAAA-MM-DD.


## Etapa 7

Foram adicionados testes JUnit 5 para o cadastro de produtos, usando um repositório em memória. Os testes verificam o cadastro válido, o nome vazio e a falta da data de cadastro.

Para executar, abra o projeto no NetBeans, clique com o botão direito no nome do projeto e selecione Test (Testar). Os testes não precisam do MySQL. Na primeira execução, o Maven pode precisar de internet para baixar o JUnit.
