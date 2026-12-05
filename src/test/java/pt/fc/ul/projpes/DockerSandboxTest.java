package pt.fc.ul.projpes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Testes da classe DockerSandbox.
 */
public class DockerSandboxTest {

    /**
     * Diretório temporário usado durante os testes.
     */
    @TempDir
    private Path temporaryDirectory;

    /**
     * Verifica se o comando Docker é construído corretamente.
     */
    @Test
    public void buildsDockerCommand() {
        List<String> capturedCommand = new ArrayList<>();

        CommandRunner runner = command -> {
            capturedCommand.addAll(Arrays.asList(command));

            return new CommandExecutor.CommandResult(
                    0,
                    "success");
        };

        DockerSandbox sandbox = new DockerSandbox(runner);

        CommandExecutor.CommandResult result = sandbox.run(
                temporaryDirectory,
                "ubuntu:24.04",
                "echo hello");

        assertEquals(0, result.exitCode());
        assertTrue(capturedCommand.contains("docker"));
        assertTrue(capturedCommand.contains("--rm"));
        assertTrue(capturedCommand.contains("-v"));
        assertTrue(capturedCommand.contains("-w"));
        assertTrue(capturedCommand.contains("ubuntu:24.04"));
        assertTrue(capturedCommand.contains("echo hello"));
    }

    /**
     * Verifica se um diretório inexistente é rejeitado.
     */
    @Test
    public void rejectsUnknownDirectory() {
        CommandRunner runner = command ->
                new CommandExecutor.CommandResult(
                        0,
                        "success");

        DockerSandbox sandbox = new DockerSandbox(runner);

        Path unknownDirectory = temporaryDirectory.resolve(
                "diretorio-inexistente");

        assertThrows(
                IllegalArgumentException.class,
                () -> sandbox.run(
                        unknownDirectory,
                        "ubuntu:24.04",
                        "echo hello"));
    }
}
