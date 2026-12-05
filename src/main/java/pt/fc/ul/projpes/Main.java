package pt.fc.ul.projpes;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * Ponto de entrada da harness.
 */
public final class Main {

    /**
     * Código de execução bem-sucedida.
     */
    private static final int SUCCESS_CODE = 0;

    /**
     * Código de erro durante a execução.
     */
    private static final int FAILURE_CODE = 1;

    /**
     * Código de argumentos inválidos.
     */
    private static final int INVALID_ARGUMENTS_CODE = 2;

    /**
     * Número esperado de argumentos para o comando init.
     */
    private static final int INIT_ARGUMENT_COUNT = 6;

    /**
     * Índice do comando.
     */
    private static final int COMMAND_INDEX = 0;

    /**
     * Índice do diretório.
     */
    private static final int DIRECTORY_INDEX = 1;

    /**
     * Índice do nome do projeto.
     */
    private static final int PROJECT_NAME_INDEX = 2;

    /**
     * Índice do groupId.
     */
    private static final int GROUP_ID_INDEX = 3;

    /**
     * Índice do artifactId.
     */
    private static final int ARTIFACT_ID_INDEX = 4;

    /**
     * Índice do package.
     */
    private static final int PACKAGE_INDEX = 5;

    private Main() {
        // Impede a criação de objetos desta classe.
    }

    /**
     * Executa a aplicação.
     *
     * @param args argumentos da linha de comandos
     */
    public static void main(final String[] args) {
        System.exit(run(args));
    }

    /**
     * Processa os argumentos da aplicação.
     *
     * @param args argumentos da linha de comandos
     * @return código de saída da aplicação
     */
    public static int run(final String[] args) {
        if (args == null || args.length == 0) {
            printUsage();
            return INVALID_ARGUMENTS_CODE;
        }

        if ("verify".equals(args[COMMAND_INDEX])) {
            return runVerify();
        }

        if ("init".equals(args[COMMAND_INDEX])) {
            return runInit(args);
        }

        printUsage();
        return INVALID_ARGUMENTS_CODE;
    }

    /**
     * Executa a pipeline de qualidade.
     *
     * @return código de saída da execução
     */
    private static int runVerify() {
        QualityPipeline pipeline = new QualityPipeline(
                new CommandExecutor());

        List<StepResult> results = pipeline.run();

        PipelineReport report = new PipelineReport();
        System.out.print(report.generate(results));

        boolean success = results.stream()
                .allMatch(StepResult::isSuccessful);

        if (success) {
            return SUCCESS_CODE;
        }

        return FAILURE_CODE;
    }

    /**
     * Inicializa um novo projeto.
     *
     * @param args argumentos da inicialização
     * @return código de saída da execução
     */
    private static int runInit(final String[] args) {
        if (args.length != INIT_ARGUMENT_COUNT) {
            printUsage();
            return INVALID_ARGUMENTS_CODE;
        }

        try {
            ProjectConfig config = new ProjectConfig(
                    args[PROJECT_NAME_INDEX],
                    args[GROUP_ID_INDEX],
                    args[ARTIFACT_ID_INDEX],
                    args[PACKAGE_INDEX]);

            ProjectInitializer initializer =
                    new ProjectInitializer();

            initializer.initialize(
                    Path.of(args[DIRECTORY_INDEX]),
                    config);

            System.out.println(
                    "Projeto criado em: "
                            + args[DIRECTORY_INDEX]);

            return SUCCESS_CODE;
        } catch (IOException | IllegalArgumentException exception) {
            System.err.println(
                    "Não foi possível criar o projeto: "
                            + exception.getMessage());

            return FAILURE_CODE;
        }
    }

    /**
     * Apresenta a utilização da aplicação.
     */
    private static void printUsage() {
        System.out.println("Utilização:");
        System.out.println("  Main verify");
        System.out.println(
                "  Main init <diretório> <nome> <groupId>"
                        + " <artifactId> <package>");
    }
}
