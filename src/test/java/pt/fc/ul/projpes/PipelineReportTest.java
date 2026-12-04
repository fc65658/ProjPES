package pt.fc.ul.projpes;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Testes da classe PipelineReport.
 */
public class PipelineReportTest {

    /**
     * Verifica o relatório quando todas as etapas passam.
     */
    @Test
    public void reportsSuccessfulPipeline() {
        List<StepResult> results = List.of(
                new StepResult("pre-commit", 0, ""),
                new StepResult("maven verify", 0, ""));

        String report = new PipelineReport().generate(results);

        assertTrue(report.contains("[OK] pre-commit"));
        assertTrue(report.contains("[OK] maven verify"));
        assertTrue(report.contains(
                "Pipeline concluída com sucesso."));
    }

    /**
     * Verifica o relatório quando uma etapa falha.
     */
    @Test
    public void reportsFailedPipeline() {
        List<StepResult> results = List.of(
                new StepResult("pre-commit", 0, ""),
                new StepResult("maven verify", 1, ""));

        String report = new PipelineReport().generate(results);

        assertTrue(report.contains("[OK] pre-commit"));
        assertTrue(report.contains("[ERRO] maven verify"));
        assertTrue(report.contains(
                "Pipeline concluída com erros."));
    }
}
