package pt.fc.ul.projpes;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;

/**
 * Cria a estrutura inicial de um projeto Maven.
 */
public final class ProjectInitializer {

    /**
     * Inicializa um novo projeto.
     *
     * @param projectDirectory diretório onde o projeto será criado
     * @param config configuração do projeto
     * @throws IOException se não for possível criar os ficheiros
     */
    public void initialize(
            final Path projectDirectory,
            final ProjectConfig config) throws IOException {

        Objects.requireNonNull(projectDirectory);
        Objects.requireNonNull(config);

        Files.createDirectories(projectDirectory);

        Path packagePath = Path.of(config.packagePath());

        Files.createDirectories(
                projectDirectory
                        .resolve("src/main/java")
                        .resolve(packagePath));

        Files.createDirectories(
                projectDirectory
                        .resolve("src/test/java")
                        .resolve(packagePath));

        writeIfAbsent(
                projectDirectory.resolve("pom.xml"),
                createPom(config));

        writeIfAbsent(
                projectDirectory.resolve(".gitignore"),
                "target/\n");
    }

    /**
     * Cria o conteúdo do pom.xml.
     *
     * @param config configuração do projeto
     * @return conteúdo XML do Maven
     */
    private String createPom(final ProjectConfig config) {
        return """
                <?xml version="1.0" encoding="UTF-8"?>
                <project xmlns="http://maven.apache.org/POM/4.0.0"
                         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
                         https://maven.apache.org/xsd/maven-4.0.0.xsd">
                    <modelVersion>4.0.0</modelVersion>

                    <groupId>%s</groupId>
                    <artifactId>%s</artifactId>
                    <version>1.0-SNAPSHOT</version>

                    <properties>
                        <maven.compiler.release>21</maven.compiler.release>
                        <project.build.sourceEncoding>
                            UTF-8
                        </project.build.sourceEncoding>
                    </properties>
                </project>
                """.formatted(
                config.groupId(),
                config.artifactId());
    }

    /**
     * Cria um ficheiro apenas se ainda não existir.
     *
     * @param file ficheiro a criar
     * @param content conteúdo do ficheiro
     * @throws IOException se não for possível escrever
     */
    private void writeIfAbsent(
            final Path file,
            final String content) throws IOException {

        if (!Files.exists(file)) {
            Files.writeString(
                    file,
                    content,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE_NEW);
        }
    }
}
