package pt.fc.ul.projpes;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Testes da classe ProjectInitializer.
 */
public class ProjectInitializerTest {

    /**
     * Diretório temporário usado durante o teste.
     */
    @TempDir
    private Path temporaryDirectory;

    /**
     * Verifica se a estrutura inicial é criada.
     *
     * @throws IOException se ocorrer um erro de escrita
     */
    @Test
    public void createsMavenProjectStructure() throws IOException {
        ProjectConfig config = new ProjectConfig(
                "Demo",
                "pt.fc.ul",
                "demo",
                "pt.fc.ul.demo");

        ProjectInitializer initializer = new ProjectInitializer();

        initializer.initialize(temporaryDirectory, config);

        assertTrue(Files.exists(
                temporaryDirectory.resolve("pom.xml")));

        assertTrue(Files.exists(
                temporaryDirectory.resolve(".gitignore")));

        assertTrue(Files.isDirectory(
                temporaryDirectory.resolve(
                        "src/main/java/pt/fc/ul/demo")));

        assertTrue(Files.isDirectory(
                temporaryDirectory.resolve(
                        "src/test/java/pt/fc/ul/demo")));
    }
}
