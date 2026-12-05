package pt.fc.ul.projpes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Testes da classe QualityPipeline.
 */
public class QualityPipelineTest {

    /**
     * Diretório temporário usado no teste.
     */
    @TempDir
    private Path temporaryDirectory;

    /**
     * Verifica se todas as etapas são executadas com sucesso.
     */
    @Test
    public void runsAllStepsSuccessfully() {
        CommandRunner runner = command ->
                new CommandExecutor.CommandResult(0, "success");

        QualityPipeline pipeline = new QualityPipeline(runner);

        List<StepResult> results = pipeline.run();

        assertEquals(2, results.size());
        assertTrue(results.get(0).isSuccessful());
        assertTrue(results.get(1).isSuccessful());
    }

    /**
     * Verifica se uma falha numa etapa é registada.
     */
    @Test
    public void recordsFailedStep() {
        CommandRunner runner = command -> {
            if (command[0].equals("mvn")) {
                return new CommandExecutor.CommandResult(
                        1,
                        "Maven failed");
            }

            return new CommandExecutor.CommandResult(
                    0,
                    "Pre-commit passed");
        };

        QualityPipeline pipeline = new QualityPipeline(runner);

        List<StepResult> results = pipeline.run();

        assertTrue(results.get(0).isSuccessful());
        assertFalse(results.get(1).isSuccessful());
    }

    /**
     * Verifica a execução da pipeline dentro do Docker.
     */
    @Test
    public void runsPipelineInDocker() {
        List<String> capturedCommand = new ArrayList<>();

        CommandRunner runner = command -> {
            capturedCommand.addAll(Arrays.asList(command));

            return new CommandExecutor.CommandResult(
                    0,
                    "success");
        };

        QualityPipeline pipeline = new QualityPipeline(runner);

        List<StepResult> results = pipeline.runInDocker(
                temporaryDirectory,
                "ubuntu:24.04");

        assertEquals(2, results.size());
        assertTrue(results.get(0).isSuccessful());
        assertTrue(results.get(1).isSuccessful());
        assertTrue(capturedCommand.contains("docker"));
    }
}
