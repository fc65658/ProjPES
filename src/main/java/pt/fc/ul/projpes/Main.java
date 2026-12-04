package pt.fc.ul.projpes;

import java.util.List;

/**
 * Ponto de entrada da harness.
 */
public final class Main {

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
     * Processa os argumentos e executa a operação pedida.
     *
     * @param args argumentos da linha de comandos
     * @return código de saída da aplicação
     */
    public static int run(final String[] args) {
        if (args == null
                || args.length != 1
                || !"verify".equals(args[0])) {

            printUsage();
            return 2;
        }

        QualityPipeline pipeline = new QualityPipeline(
                new CommandExecutor());

        List<StepResult> results = pipeline.run();

        PipelineReport report = new PipelineReport();
        System.out.print(report.generate(results));

        boolean success = results.stream()
                .allMatch(StepResult::isSuccessful);

        return success ? 0 : 1;
    }

    /**
     * Apresenta a utilização da aplicação.
     */
    private static void printUsage() {
        System.out.println("Utilização: java -jar harness.jar verify");
    }
}
