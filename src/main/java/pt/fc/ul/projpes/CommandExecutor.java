package pt.fc.ul.projpes;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Executa comandos do sistema operativo.
 */
public final class CommandExecutor implements CommandRunner {

    /**
     * Executa um comando e recolhe o seu resultado.
     *
     * @param command comando e respetivos argumentos
     * @return resultado da execução
     */
    @Override
    public CommandResult execute(final String... command) {
        if (command == null) {
            throw new NullPointerException("O comando não pode ser null");
        }

        if (command.length == 0) {
            throw new IllegalArgumentException(
                    "O comando não pode estar vazio");
        }

        ProcessBuilder processBuilder = new ProcessBuilder(command);
        processBuilder.redirectErrorStream(true);

        try {
            Process process = processBuilder.start();

            String output = new String(
                    process.getInputStream().readAllBytes(),
                    StandardCharsets.UTF_8);

            int exitCode = process.waitFor();

            return new CommandResult(exitCode, output);
        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Não foi possível executar o comando",
                    exception);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();

            throw new IllegalStateException(
                    "A execução do comando foi interrompida",
                    exception);
        }
    }

    /**
     * Resultado da execução de um comando.
     *
     * @param exitCode código devolvido pelo processo
     * @param output saída do processo
     */
    public record CommandResult(int exitCode, String output) {

        /**
         * Indica se o comando terminou com sucesso.
         *
         * @return true se o código de saída for zero
         */
        public boolean isSuccessful() {
            return exitCode == 0;
        }
    }
}
