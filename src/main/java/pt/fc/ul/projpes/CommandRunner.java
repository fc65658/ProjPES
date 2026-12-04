package pt.fc.ul.projpes;

/**
 * Abstração para execução de comandos.
 */
@FunctionalInterface
public interface CommandRunner {

    /**
     * Executa um comando.
     *
     * @param command comando e argumentos
     * @return resultado da execução
     */
    CommandExecutor.CommandResult execute(String... command);
}
