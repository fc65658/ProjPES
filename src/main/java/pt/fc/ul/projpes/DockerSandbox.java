package pt.fc.ul.projpes;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

/**
 * Executa comandos dentro de contentores Docker.
 */
public final class DockerSandbox {

    /**
     * Executor utilizado para executar comandos Docker.
     */
    private final CommandRunner commandRunner;

    /**
     * Cria um sandbox Docker.
     *
     * @param runner executor de comandos
     */
    public DockerSandbox(final CommandRunner runner) {
        this.commandRunner = Objects.requireNonNull(runner);
    }

    /**
     * Executa um comando dentro de um contentor.
     *
     * @param projectDirectory diretório do projeto
     * @param image imagem Docker a utilizar
     * @param command comando a executar
     * @return resultado da execução
     */
    public CommandExecutor.CommandResult run(
            final Path projectDirectory,
            final String image,
            final String command) {

        validateArguments(projectDirectory, image, command);

        String volume = projectDirectory
                .toAbsolutePath()
                .normalize()
                + ":/workspace";

        return commandRunner.execute(
                "docker",
                "run",
                "--rm",
                "-v",
                volume,
                "-w",
                "/workspace",
                image,
                "sh",
                "-c",
                command);
    }

    /**
     * Valida os argumentos da execução.
     *
     * @param projectDirectory diretório do projeto
     * @param image imagem Docker
     * @param command comando a executar
     */
    private void validateArguments(
            final Path projectDirectory,
            final String image,
            final String command) {

        Objects.requireNonNull(projectDirectory);

        if (!Files.isDirectory(projectDirectory)) {
            throw new IllegalArgumentException(
                    "O diretório do projeto não existe");
        }

        if (image == null || image.isBlank()) {
            throw new IllegalArgumentException(
                    "A imagem Docker não pode estar vazia");
        }

        if (command == null || command.isBlank()) {
            throw new IllegalArgumentException(
                    "O comando não pode estar vazio");
        }
    }
}
