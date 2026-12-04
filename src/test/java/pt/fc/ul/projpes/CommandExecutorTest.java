package pt.fc.ul.projpes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Testes da classe CommandExecutor.
 */
public class CommandExecutorTest {

    private final CommandExecutor executor = new CommandExecutor();

    /**
     * Verifica se um comando válido é executado com sucesso.
     */
    @Test
    public void executesJavaVersionCommand() {
        CommandExecutor.CommandResult result =
                executor.execute("java", "-version");

        assertEquals(0, result.exitCode());
        assertTrue(result.isSuccessful());
        assertTrue(result.output().toLowerCase().contains("version"));
    }

    /**
     * Verifica se um comando inexistente gera uma exceção.
     */
    @Test
    public void throwsExceptionForUnknownCommand() {
        assertThrows(
                IllegalStateException.class,
                () -> executor.execute("comando-inexistente"));
    }

    /**
     * Verifica se um comando vazio gera uma exceção.
     */
    @Test
    public void throwsExceptionForEmptyCommand() {
        assertThrows(
                IllegalArgumentException.class,
                () -> executor.execute());
    }

    /**
     * Verifica se um comando null gera uma exceção.
     */
    @Test
    public void throwsExceptionForNullCommand() {
        assertThrows(
                NullPointerException.class,
                () -> executor.execute((String[]) null));
    }
}
