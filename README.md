# 🎓 Sistema de Gerenciamento Acadêmico (Java + JDBC)

Projeto desenvolvido como trabalho de conclusão do módulo de **JDBC (Java Database Connectivity)** pela **Fuctura Tecnologia**. A aplicação consiste em um sistema via console (CLI) para o gerenciamento completo de uma instituição de ensino, realizando operações de CRUD integradas a um banco de dados relacional **PostgreSQL**.

---

## 🚀 Funcionalidades

O sistema permite o gerenciamento completo (Cadastrar, Listar, Atualizar e Excluir) das seguintes entidades:

* **Alunos:** Controle de matrícula (gerada via função no banco), nome, idade e celular.
* **Professores:** Registro de matrícula, nome e telefone de contato.
* **Disciplinas:** Cadastro de código, nome, carga horária e vínculo com o professor responsável (chave estrangeira).
* **Matrículas:** Associação entre alunos e disciplinas com registro da data de matrícula (`dd/MM/yyyy`).

---

## 🛠️ Tecnologias e Conceitos Aplicados

* **Java (JDK 17+):** Programação Orientada a Objetos, manipulação de datas (`LocalDate` e `DateTimeFormatter`), expressões regulares (Regex) para validação de entradas e uso de `Enum` para controle de menus e exceções.
* **JDBC (Java Database Connectivity):** Uso de `Connection`, `PreparedStatement` (prevenção contra SQL Injection), `ResultSet` e gerenciamento de recursos com `try-with-resources`.
* **PostgreSQL:** Modelagem relacional com chaves primárias, chaves estrangeiras (integridade referencial) e funções SQL (`gerar_matricula()`).
* **Arquitetura em Camadas:** Separação clara de responsabilidades entre `Menu` (interface CLI), `Service` (regras de negócio e validação), `DAO` (persistência de dados), `Entity` (modelos) e `Infrastructure` (fábrica de conexões).
* **Maven:** Gerenciamento de dependências e empacotamento em arquivo executável (`.jar`).

---

## 🗄️ Modelagem do Banco de Dados

```mermaid
erDiagram
    PROFESSOR ||--o{ DISCIPLINA : ministra
    ALUNO ||--o{ MATRICULA : realiza
    DISCIPLINA ||--o{ MATRICULA : possui

    PROFESSOR {
        varchar matricula PK
        varchar nome
        varchar telefone
    }
    ALUNO {
        varchar matricula PK
        varchar nome
        int idade
        varchar celular
    }
    DISCIPLINA {
        varchar codigo PK
        varchar nome
        varchar carga_horaria
        varchar professor_matricula FK
    }
    MATRICULA {
        int id PK
        date data_matricula
        varchar aluno_matricula FK
        varchar disciplina_codigo FK
    }
```

---

## 📂 Estrutura do Projeto

```text
src/main/java/br/com/fuctura
|-- Aplicacao.java                 # Classe principal (ponto de entrada)
|-- dao/                           # Acesso a dados e comandos SQL (CRUD)

|   |-- AlunoDAO.java
|   |-- DisciplinaDAO.java
|   |-- MatriculaDAO.java
|   `-- ProfessorDAO.java
|-- entity/                        # Classes de modelo (Entidades)

|   |-- Aluno.java
|   |-- Disciplina.java
|   |-- Matricula.java
|   `-- Professor.java
|-- enums/                         # Enumerações para controle de opções
|   `-- OpcoesEnum.java
|-- infrastructure/                # Configuração e conexão com o banco
|   `-- DatabaseFactory.java
|-- menu/                          # Interface de interação via console

|   |-- AlunoMenu.java
|   |-- DisciplinaMenu.java
|   |-- MatriculaMenu.java
|   |-- MenuPrincipal.java
|   `-- ProfessorMenu.java
`-- service/                       # Regras de negócio e tratamento de entradas
    |-- AlunoService.java
    |-- DisciplinaService.java
    |-- MatriculaService.java
    `-- ProfessorService.java
```

---

## ⚙️ Como Configurar e Executar

### 1. Pré-requisitos
* Java JDK instalado (versão 17 ou superior).
* Banco de dados **PostgreSQL** ativo.
* Maven configurado (ou IDE como Eclipse / IntelliJ).

### 2. Clonar o Repositório
```bash
git clone https://github.com
cd fuc-sistemaGerenciadorAcademico
```

### 3. Configuração do Banco de Dados
Crie o banco de dados `db_sistemagerenciamentoacademico` no PostgreSQL com as tabelas `aluno`, `professor`, `disciplina` e `matricula` (além da função `gerar_matricula()`).

Em seguida, configure o arquivo `src/main/resources/application.properties` com as suas credenciais:

```properties
url=jdbc:postgresql://localhost:5432/db_sistemagerenciamentoacademico
user=seu_usuario
password=sua_senha
```

### 4. Executando pela IDE
1. Importe o projeto como um **Projeto Maven existente** na sua IDE.
2. Execute a classe `br.com.fuctura.Aplicacao`.

### 5. Gerando e Executando o Arquivo `.jar`
Para compilar e empacotar o projeto com todas as dependências na pasta `target`:

```bash
mvn clean package
```

Para executar o sistema diretamente pelo terminal:

```bash
java -jar target/fuc-sistemaGerenciadorAcademico-0.0.1-SNAPSHOT.jar
```

---

## 👨‍💻 Autor

Desenvolvido por **[ho-k-kim](https://github.com)** durante a formação Java na **Fuctura Tecnologia**.
