package pt.fc.ul.projpes;

/**
 * Etapas executadas pela pipeline de qualidade.
 */
public enum PipelineStep {

    /**
     * Executa os pre-commit hooks.
     */
    PRE_COMMIT(
            "pre-commit",
            new String[] {"pre-commit", "run", "--all-files"}),

    /**
     * Executa os testes e o Checkstyle através do Maven.
     */
    MAVEN_VERIFY(
            "maven verify",
            new String[] {"mvn", "verify"});

    /**
     * Nome da etapa.
     */
    private final String name;

    /**
     * Comando executado pela etapa.
     */
    private final String[] command;

    PipelineStep(
            final String stepName,
            final String[] commandArguments) {

        this.name = stepName;
        this.command = commandArguments;
    }

    /**
     * Obtém o nome da etapa.
     *
     * @return nome da etapa
     */
    public String getName() {
        return name;
    }

    /**
     * Obtém o comando da etapa.
     *
     * @return cópia do comando
     */
    public String[] getCommand() {
        return command.clone();
    }
}
