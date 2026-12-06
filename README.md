# Agenda Telefônica – CRUD em Java + JDBC + MySQL

## Requisitos
- JDK 17+, Maven, MySQL 8

## Como executar
1. Importe o banco:  `mysql -u root -p < sql/agenda_telefonica.sql`
2. Ajuste usuário/senha em `src/main/java/agenda/ConexaoBD.java`
3. Execute:  `mvn compile exec:java -Dexec.mainClass=agenda.AgendaTeste`
   (ou abra o projeto no IntelliJ/Eclipse/NetBeans como projeto Maven e rode `AgendaTeste`)

## Estrutura
- `Contato` – modelo (nome, telefone, email)
- `AgendaTelefonica` – CRUD com JDBC (adicionar, remover, buscar, listar, atualizar)
- `ContatoNaoEncontradoException` – exceção personalizada
- `ConexaoBD` – conexão com o MySQL
- `AgendaTeste` – menu interativo (main)
