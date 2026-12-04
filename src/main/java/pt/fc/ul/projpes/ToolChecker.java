package pt.fc.ul.projpes;

import java.util.Objects;

/**
 * Verifica se as ferramentas necessárias estão disponíveis.
 */
public final class ToolChecker {

    /**
    * Executor utilizado para executar comandos.
    */
    private final CommandExecutor commandExecutor;

    /**
    * Cria um verificador de ferramentas.
    *
    * @param executor executor utilizado para executar comandos
    */
    public ToolChecker(final CommandExecutor executor) {
        this.commandExecutor = Objects.requireNonNull(executor);
    }

    /**
     * Verifica se um comando está disponível no sistema.
     *
     * @param command nome do comando
     * @param versionArgument argumento usado para pedir a versão
     * @return true se o comando estiver disponível
     */
    public boolean isAvailable(
            final String command,
            final String versionArgument) {

        if (command == null || command.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do comando não pode estar vazio");
        }

        if (versionArgument == null || versionArgument.isBlank()) {
            throw new IllegalArgumentException(
                    "O argumento da versão não pode estar vazio");
        }

        try {
            CommandExecutor.CommandResult result =
                    commandExecutor.execute(command, versionArgument);

            return result.isSuccessful();
        } catch (IllegalStateException exception) {
            return false;
        }
    }

    /**
     * Verifica se o Java está instalado.
     *
     * @return true se o Java estiver disponível
     */
    public boolean isJavaAvailable() {
        return isAvailable("java", "-version");
    }

    /**
     * Verifica se o Maven está instalado.
     *
     * @return true se o Maven estiver disponível
     */
    public boolean isMavenAvailable() {
        return isAvailable("mvn", "--version");
    }

    /**
     * Verifica se o Git está instalado.
     *
     * @return true se o Git estiver disponível
     */
    public boolean isGitAvailable() {
        return isAvailable("git", "--version");
    }

    /**
     * Verifica se o Docker está instalado.
     *
     * @return true se o Docker estiver disponível
     */
    public boolean isDockerAvailable() {
        return isAvailable("docker", "--version");
    }
}
