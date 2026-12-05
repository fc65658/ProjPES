package pt.fc.ul.projpes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Testes da classe ProjectConfig.
 */
public class ProjectConfigTest {

    /**
     * Verifica a conversão do package para caminho.
     */
    @Test
    public void convertsPackageToPath() {
        ProjectConfig config = new ProjectConfig(
                "Demo",
                "pt.fc.ul",
                "demo",
                "pt.fc.ul.demo");

        assertEquals("pt/fc/ul/demo", config.packagePath());
    }

    /**
     * Verifica se uma configuração inválida é rejeitada.
     */
    @Test
    public void rejectsEmptyProjectName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ProjectConfig(
                        "",
                        "pt.fc.ul",
                        "demo",
                        "pt.fc.ul.demo"));
    }
}
