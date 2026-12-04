package pt.fc.ul.projpes;

import java.util.List;
import java.util.Objects;

/**
 * Gera um relatório com os resultados da pipeline.
 */
public final class PipelineReport {

    /**
     * Gera um relatório textual.
     *
     * @param results resultados das etapas
     * @return relatório textual
     */
    public String generate(final List<StepResult> results) {
        Objects.requireNonNull(results);

        StringBuilder report = new StringBuilder();
        boolean pipelineSuccessful = true;

        for (StepResult result : results) {
            boolean stepSuccessful = result.isSuccessful();

            if (stepSuccessful) {
                report.append("[OK] ");
            } else {
                report.append("[ERRO] ");
            }

            report.append(result.stepName())
                    .append(System.lineSeparator());

            pipelineSuccessful = pipelineSuccessful && stepSuccessful;
        }

        report.append(System.lineSeparator());

        if (pipelineSuccessful) {
            report.append("Pipeline concluída com sucesso.");
        } else {
            report.append("Pipeline concluída com erros.");
        }

        report.append(System.lineSeparator());

        return report.toString();
    }
}
