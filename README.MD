<h2> Autores</h2>

<table>
  <tr>
    <td align="center"><a href="https://github.com/aadriellyy" target="_blank"><img style="border-radius: 50%;" src="https://github.com/aadriellyy.png" width="100px;" alt="Lucas Issamu"/><br /><sub><b>Adrielly Lima</b></sub></a><br /></td>
    <td align="center"><a href="https://github.com/hashimotz07" target="_blank"><img style="border-radius: 50%;" src="https://https://github.com/hashimotz07.png" width="100px;" alt="Lucas Issamu"/><br /><sub><b>Lucas Issamu</b></sub></a><br /></td>
    <td align="center"><a href="https://github.com/pedro-neris" target="_blank"><img style="border-radius: 50%;" src="https://github.com/pedro-neris.png" width="100px;" alt="Pedro Neris"/><br /><sub><b>Pedro Neris </b></sub></a><br /></td>
</table>

# AvaliaUnB

Este projeto, desenvolvido para fins acadêmicos, implementa um sistema de avaliação acadêmica desenvolvido em Java para gerenciamento de avaliações de professores e disciplinas, visando trabalhar conceitos de Programação Orientada a Objetos e boas práticas de código, além de integração de uma aplicação com um banco de dados em MySQL. A interface gráfica foi desenvolvida utilizando Java Swing. A IDE Netbeans foi a principal utilizada. 

## Integração com o banco de dados
A interface gráfica utiliza as classes DAO para se comunicar com o banco de dados: as telas chamam métodos presentes nas classes DAO desejadas, passando argumentos, e os métodos DAO executam queries para o banco de dados. Como o projeto roda localmente, todas as requisições são feitas internamente na aplicação. 

## Tecnologias Utilizadas

- Java (linguagem utilizada para o projeto)
- MySQL (banco de dados)

## Configuração do Banco de Dados

### 1. Instalação do MySQL

Instale o MySQL Server e certifique-se de que esteja rodando na porta padrão **3306**.

### 2. Configuração de Credenciais

As configurações padrão do banco estão definidas no arquivo [`ConnectionFactory.java`](src/Connection/ConnectionFactory.java):

```java
private static final String URL = "jdbc:mysql://localhost:3306";
private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/avaliaunb";
private static final String USER = "root";
private static final String PASS = "1234";
```

### 3. Ajustar credenciais (se necessário)

Se suas credenciais do MySQL forem diferentes, edite o arquivo [`ConnectionFactory.java`](src/Connection/ConnectionFactory.java):

1. Altere `USER` para seu usuário MySQL
2. Altere `PASS` para sua senha MySQL
3. Mantenha a URL caso esteja usando a configuração padrão

### 4. Criação do banco de dados

O sistema **cria automaticamente** o banco de dados `avaliaunb` e todas as tabelas necessárias na primeira execução. Não é necessário criar manualmente.

### 5. População Inicial (Seeding)

O sistema possui um arquivos com seeding automático que popula as tabelas com dados iniciais:
- **Disciplinas:** Carregadas automaticamente via [`SeedingDisciplinas.java`](src/seeding/SeedingDisciplinas.java)
- **Professores:** Carregados automaticamente via [`SeedingProfs.java`](src/seeding/SeedingProfs.java)



