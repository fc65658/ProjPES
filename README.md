# Java Harness

Projeto base para testar código Java com Maven, JUnit 5 e Checkstyle.

## Requisitos

- Java 21
- Maven 3.9 ou superior

## Comandos principais

```bash
mvn test
mvn verify
```

`mvn test` compila o projeto e executa os testes JUnit.

`mvn verify` executa os testes e valida o estilo do código com Checkstyle.

## Estrutura

```text
src/
├── main/java/    código da aplicação
└── test/java/    testes JUnit

pom.xml           dependências e plugins Maven
checkstyle.xml    regras de estilo
.gitignore        ficheiros ignorados pelo Git
```

## Fluxo de trabalho em equipa

Cada alteração deve ser feita numa branch própria e submetida com um commit pequeno:

```bash
git switch -c nome-da-tarefa
git add .
git commit -m "configura projeto Maven e JUnit"
git push -u origin nome-da-tarefa
```

Antes de começar uma nova tarefa:

```bash
git switch main
git pull origin main
```
