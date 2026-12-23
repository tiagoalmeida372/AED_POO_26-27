package pt.ufp.robolabyrinth.gestao;

import pt.ufp.robolabyrinth.modelo.Entidade;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** R4: guarda o que foi removido, em memória e num ficheiro de texto (uma linha por entidade). */
public class Arquivo {

    /** Ficheiro de texto do arquivo. */
    private final Path ficheiro;

    /** Linhas arquivadas nesta execução. */
    private final List<String> linhas = new ArrayList<>();

    /**
     * Cria o arquivo. O ficheiro só é criado na primeira remoção; se já existir, acrescenta-se no fim.
     *
     * @param ficheiro caminho do ficheiro de texto
     */
    public Arquivo(Path ficheiro) {
        this.ficheiro = ficheiro;
    }

    /**
     * Arquiva uma entidade.
     *
     * @param entidade entidade que vai ser removida
     * @throws UncheckedIOException se não for possível escrever no ficheiro
     */
    void arquivar(Entidade entidade) {
        String linha = LocalDateTime.now().withNano(0) + " | " + entidade;
        try {
            if (ficheiro.getParent() != null) {
                Files.createDirectories(ficheiro.getParent());
            }
            Files.write(ficheiro, Collections.singletonList(linha), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException("Não foi possível escrever no arquivo " + ficheiro, e);
        }
        linhas.add(linha);
    }

    /**
     * Linhas arquivadas nesta execução.
     *
     * @return lista só de leitura
     */
    public List<String> getLinhas() {
        return Collections.unmodifiableList(linhas);
    }

    /**
     * Caminho do ficheiro.
     *
     * @return ficheiro de texto do arquivo
     */
    public Path getFicheiro() {
        return ficheiro;
    }
}
