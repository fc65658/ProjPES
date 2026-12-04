# ProjPES — Harness de Engenharia de Software

## 1. Descrição

Este projeto consiste no desenvolvimento de uma harness reutilizável para apoiar a criação e evolução de projetos de software.

A harness pretende automatizar práticas de engenharia de software, permitindo que agentes de desenvolvimento como Cursor, Claude, Codex ou OpenCode trabalhem sobre projetos com um processo controlado, reproduzível e verificável.

A solução será desenvolvida em Java e utilizará Maven para a gestão do projeto, JUnit para testes, Checkstyle para análise estática e GitHub Actions para integração contínua.

---

## 2. Objetivos

A harness deverá permitir:

- configurar novos projetos;
- verificar se o ambiente possui as ferramentas necessárias;
- executar automaticamente testes e validações de qualidade;
- automatizar o processo de build;
- executar tarefas num ambiente isolado e reproduzível;
- produzir informação sobre o resultado das validações;
- manter um processo de desenvolvimento rastreável através do Git;
- apoiar o trabalho de agentes de desenvolvimento.

---

## 3. Contexto escolhido

O contexto escolhido é o de uma ferramenta de linha de comandos para projetos Java Maven.

A harness deverá conseguir verificar e preparar um projeto e executar uma pipeline de qualidade composta por:

1. validação do ambiente;
2. execução dos pre-commit hooks;
3. compilação do projeto;
4. execução dos testes JUnit;
5. execução do Checkstyle;
6. apresentação do resultado final.

Numa fase posterior, a pipeline poderá ser executada num contentor Docker, garantindo um ambiente isolado e reproduzível.

---

## 4. Arquitetura planeada

A aplicação será organizada em componentes com responsabilidades distintas:

```text
Main
 ├── ProjectConfig
 ├── ToolChecker
 ├── ProjectInitializer
 ├── CommandExecutor
 ├── QualityPipeline
 ├── DockerSandbox
 └── PipelineReport
```

### Componentes principais

- `Main` — ponto de entrada da aplicação.
- `ProjectConfig` — representa a configuração de um projeto.
- `ToolChecker` — verifica se Java, Maven, Git e Docker estão instalados.
- `ProjectInitializer` — prepara a estrutura inicial de um projeto.
- `CommandExecutor` — executa comandos do sistema operativo.
- `QualityPipeline` — coordena as várias etapas de validação.
- `DockerSandbox` — executa tarefas dentro de um ambiente isolado.
- `PipelineReport` — apresenta os resultados da execução.

---

## 5. Estrutura prevista

```text
ProjPES/
├── .github/
│   └── workflows/
│       └── maven.yml
├── .gitignore
├── .pre-commit-config.yaml
├── Dockerfile
├── README.md
├── pom.xml
├── checkstyle.xml
├── harness.yml
└── src/
    ├── main/
    │   └── java/
    │       └── pt/
    │           └── fc/
    │               └── ul/
    │                   └── projpes/
    │                       ├── Main.java
    │                       ├── ProjectConfig.java
    │                       ├── ProjectInitializer.java
    │                       ├── CommandExecutor.java
    │                       ├── ToolChecker.java
    │                       ├── QualityPipeline.java
    │                       ├── PipelineStep.java
    │                       ├── StepResult.java
    │                       ├── PipelineReport.java
    │                       └── DockerSandbox.java
    └── test/
        └── java/
            └── pt/
                └── fc/
                    └── ul/
                        └── projpes/
                            ├── ToolCheckerTest.java
                            ├── CommandExecutorTest.java
                            └── QualityPipelineTest.java
```

---

## 6. Requisitos

Para executar o projeto é necessário ter instalado:

- Java 21 ou superior;
- Maven 3.9 ou superior;
- Git;
- pre-commit.

O Docker será necessário para executar a harness num ambiente isolado.

Verificar as instalações:

```bash
java -version
mvn -version
git --version
pre-commit --version
docker --version
```

---

## 7. Execução das validações

Executar apenas os testes JUnit:

```bash
mvn test
```

Executar todas as validações:

```bash
mvn verify
```

O comando `mvn verify` executa:

- compilação do projeto;
- testes JUnit;
- validação do Checkstyle;
- outras validações configuradas no Maven.

---

## 8. Pre-commit hooks

O projeto utiliza pre-commit hooks para detetar problemas antes de criar um commit.

São utilizados os seguintes hooks:

- `check-yaml` — verifica ficheiros YAML;
- `check-xml` — verifica ficheiros XML, incluindo o `pom.xml`;
- `check-merge-conflict` — deteta marcadores de conflitos;
- `detect-private-key` — impede o envio acidental de chaves privadas;
- `check-case-conflict` — deteta conflitos entre nomes de ficheiros;
- `end-of-file-fixer` — garante uma linha final nos ficheiros;
- `trailing-whitespace` — remove espaços desnecessários no final das linhas.

---

## 9. Integração contínua

O projeto utiliza GitHub Actions para executar automaticamente a pipeline quando:

- é feito um push para a branch `main`;
- é criado ou atualizado um Pull Request.

A pipeline executa:

```bash
mvn verify
```

Desta forma, cada alteração é validada automaticamente antes de ser integrada na branch principal.

---

## 10. Decisões técnicas

### Java

Java foi escolhido por ser a linguagem utilizada no projeto e por permitir executar comandos externos através da classe `ProcessBuilder`.

### Maven

Maven é utilizado para:

- gerir dependências;
- compilar o projeto;
- executar os testes;
- executar o Checkstyle;
- automatizar o ciclo de build.

### JUnit

JUnit 5 é utilizado para testar individualmente os componentes da harness.

### Checkstyle

Checkstyle é utilizado para impor regras de estilo e melhorar a consistência do código.

### GitHub Actions

GitHub Actions permite validar automaticamente cada alteração submetida ao repositório.

### Docker

Docker será utilizado para criar um ambiente de execução isolado e reproduzível.

---

## 11. Limitações

Nesta fase inicial:

- a harness está direcionada para projetos Java Maven;
- a execução depende das ferramentas instaladas no sistema;
- a integração com agentes de desenvolvimento é indireta;
- o ambiente Docker ainda poderá não estar totalmente implementado;
- não são suportadas todas as linguagens ou sistemas de build.

---

## 12. Trabalho futuro

Como evolução do projeto, pretende-se:

- implementar a configuração automática de novos projetos;
- adicionar a verificação de ferramentas instaladas;
- implementar a execução da pipeline através da linha de comandos;
- executar a pipeline dentro de Docker;
- gerar relatórios detalhados;
- adicionar métricas de cobertura de testes;
- permitir configurar diferentes tipos de projeto;
- melhorar a integração com agentes de desenvolvimento.

---

## Extra. Processo de desenvolvimento

As alterações devem ser desenvolvidas em branches próprias.

Criar uma nova branch:

```bash
git switch main
git pull origin main
git switch -c nome-da-funcionalidade
```

Depois de implementar a alteração:

```bash
pre-commit run --all-files
mvn verify
```

Criar um commit:

```bash
git add .
git commit -m "descrição da alteração"
```

Enviar a branch para o GitHub:

```bash
git push -u origin nome-da-funcionalidade
```

Por fim, deve ser criado um Pull Request para a branch `main`.

---

## Extra. Fluxo de trabalho em equipa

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
