package pt.fc.ul.projpes;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Executa a pipeline de qualidade do projeto.
 */
public final class QualityPipeline {

    /**
     * Executor utilizado para executar os comandos.
     */
    private final CommandRunner commandRunner;

    /**
     * Etapas da pipeline de qualidade.
     */
    private final List<PipelineStep> steps;

    /**
     * Cria uma pipeline de qualidade.
     *
     * @param runner executor de comandos
     */
    public QualityPipeline(final CommandRunner runner) {
        this.commandRunner = Objects.requireNonNull(runner);
        this.steps = List.of(PipelineStep.values());
    }

    /**
     * Executa todas as etapas da pipeline.
     *
     * @return resultados das etapas executadas
     */
    public List<StepResult> run() {
        List<StepResult> results = new ArrayList<>();

        for (PipelineStep step : steps) {
            CommandExecutor.CommandResult result =
                    commandRunner.execute(step.getCommand());

            results.add(new StepResult(
                    step.getName(),
                    result.exitCode(),
                    result.output()));
        }

        return List.copyOf(results);
    }
}
