package pt.fc.ul.projpes;

/**
 * Resultado de uma etapa da pipeline.
 *
 * @param stepName nome da etapa
 * @param exitCode código de saída do comando
 * @param output saída produzida pelo comando
 */
public record StepResult(
        String stepName,
        int exitCode,
        String output) {

    /**
     * Indica se a etapa foi executada com sucesso.
     *
     * @return true se o código de saída for zero
     */
    public boolean isSuccessful() {
        return exitCode == 0;
    }
}
