package pt.fc.ul.projpes;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Testes da classe ToolChecker.
 */
public class ToolCheckerTest {

    private final ToolChecker toolChecker =
            new ToolChecker(new CommandExecutor());

    /**
     * Verifica se o Java está disponível.
     */
    @Test
    public void detectsJava() {
        assertTrue(toolChecker.isJavaAvailable());
    }

    /**
     * Verifica se o Maven está disponível.
     */
    @Test
    public void detectsMaven() {
        assertTrue(toolChecker.isMavenAvailable());
    }

    /**
     * Verifica se um comando inexistente não está disponível.
     */
    @Test
    public void rejectsUnknownCommand() {
        assertFalse(
                toolChecker.isAvailable(
                        "comando-inexistente",
                        "--version"));
    }

    /**
     * Verifica se um nome vazio gera uma exceção.
     */
    @Test
    public void rejectsEmptyCommand() {
        assertThrows(
                IllegalArgumentException.class,
                () -> toolChecker.isAvailable("", "--version"));
    }

    /**
     * Verifica se um argumento vazio gera uma exceção.
     */
    @Test
    public void rejectsEmptyVersionArgument() {
        assertThrows(
                IllegalArgumentException.class,
                () -> toolChecker.isAvailable("java", ""));
    }
}
