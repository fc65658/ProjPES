package pt.fc.ul.projpes;

/**
 * Configuração de um novo projeto.
 *
 * @param projectName nome do projeto
 * @param groupId identificador Maven do grupo
 * @param artifactId identificador Maven do artefacto
 * @param packageName package principal do projeto
 */
public record ProjectConfig(
        String projectName,
        String groupId,
        String artifactId,
        String packageName) {

    /**
     * Valida a configuração recebida.
     */
    public ProjectConfig {
        validate(projectName, "O nome do projeto");
        validate(groupId, "O groupId");
        validate(artifactId, "O artifactId");
        validate(packageName, "O package");
    }

    /**
     * Obtém o caminho correspondente ao package Java.
     *
     * @return caminho do package
     */
    public String packagePath() {
        return packageName.replace('.', '/');
    }

    private static void validate(
            final String value,
            final String description) {

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    description + " não pode estar vazio");
        }
    }
}
