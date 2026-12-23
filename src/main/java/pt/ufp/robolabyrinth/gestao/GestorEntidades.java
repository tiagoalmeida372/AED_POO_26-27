package pt.ufp.robolabyrinth.gestao;

import pt.ufp.robolabyrinth.estruturas.IndiceOrdenado;
import pt.ufp.robolabyrinth.estruturas.TabelaHash;
import pt.ufp.robolabyrinth.modelo.Entidade;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Parte comum a todos os gestores (R4): uma tabela de hash principal e vários índices Red-Black com os
 * MESMOS objetos. Inserir, remover e editar passam sempre por aqui, para nada ficar dessincronizado.
 * Essas operações só são visíveis neste pacote: de fora usa-se a {@link BaseDados}.
 *
 * @param <T> tipo de entidade gerida
 */
public abstract class GestorEntidades<T extends Entidade> {

    /** Estrutura principal: ID para entidade. */
    private final TabelaHash<T> tabela = new TabelaHash<>();

    /** Índices ordenados, um por atributo pesquisável. */
    private final List<IndiceOrdenado<?, T>> indices = new ArrayList<>();

    /** Cria um gestor vazio. */
    protected GestorEntidades() { }

    /**
     * Cria um índice e regista-o, para passar a ser atualizado automaticamente.
     *
     * @param <V>      tipo do atributo
     * @param nome     nome do atributo
     * @param atributo função que lê o atributo
     * @return índice criado
     */
    protected final <V extends Comparable<? super V>> IndiceOrdenado<V, T> criarIndice(String nome,
            Function<? super T, V> atributo) {
        IndiceOrdenado<V, T> indice = new IndiceOrdenado<>(nome, atributo);
        indices.add(indice);
        return indice;
    }

    /**
     * Insere na tabela e em todos os índices.
     *
     * @param entidade entidade a inserir
     * @return false se o ID já existir
     */
    boolean inserir(T entidade) {
        if (!tabela.inserir(entidade)) {
            return false;
        }
        for (IndiceOrdenado<?, T> indice : indices) {
            indice.inserir(entidade);
        }
        return true;
    }

    /**
     * Remove da tabela e de todos os índices.
     *
     * @param id ID a remover
     * @return entidade removida, ou null se não existir
     */
    T remover(String id) {
        T entidade = tabela.remover(id);
        if (entidade != null) {
            for (IndiceOrdenado<?, T> indice : indices) {
                indice.remover(id);
            }
        }
        return entidade;
    }

    /**
     * Edita uma entidade: altera o objeto e reposiciona-o em todos os índices.
     *
     * @param id        ID a editar
     * @param alteracao o que mudar
     * @return false se o ID não existir
     */
    boolean editar(String id, Consumer<? super T> alteracao) {
        try {
            return tabela.editar(id, alteracao);
        } finally {
            // Corre mesmo que a alteração falhe a meio. O índice sabe a chave antiga e tira-a sozinho.
            T entidade = tabela.obter(id);
            if (entidade != null) {
                for (IndiceOrdenado<?, T> indice : indices) {
                    indice.inserir(entidade);
                }
            }
        }
    }

    /**
     * Procura pelo ID.
     *
     * @param id ID a procurar
     * @return entidade, ou null se não existir
     */
    public T obter(String id) {
        return tabela.obter(id);
    }

    /**
     * Lista tudo, sem ordem garantida.
     *
     * @return lista de entidades
     */
    public List<T> listar() {
        return tabela.listar();
    }

    /**
     * Número de entidades.
     *
     * @return total
     */
    public int tamanho() {
        return tabela.tamanho();
    }

    /**
     * Indica se este mesmo objeto (e não uma cópia com o mesmo ID) está registado.
     *
     * @param entidade entidade a verificar
     * @return true se estiver registado
     */
    public boolean contem(T entidade) {
        return entidade != null && tabela.obter(entidade.getId()) == entidade;
    }

    /**
     * R4: verifica se a tabela e os índices têm exatamente os mesmos objetos, nas posições certas.
     *
     * @return lista de problemas; vazia se estiver tudo consistente
     */
    public List<String> validarConsistencia() {
        List<String> erros = new ArrayList<>();
        for (IndiceOrdenado<?, T> indice : indices) {
            if (indice.tamanho() != tabela.tamanho()) {
                erros.add("Índice " + indice.getNome() + " tem " + indice.tamanho()
                        + " entidades e a tabela tem " + tabela.tamanho());
            }
            for (T entidade : tabela.listar()) {
                if (!indice.estaCorreto(entidade)) {
                    erros.add(entidade.getTipo() + " " + entidade.getId() + " desatualizado no índice "
                            + indice.getNome());
                }
            }
        }
        return erros;
    }

    /**
     * Fica só com as entidades que cumprem uma condição, mantendo a ordem.
     *
     * @param origem   entidades de partida
     * @param condicao condição a cumprir
     * @return nova lista filtrada
     */
    protected List<T> filtrar(List<T> origem, Predicate<? super T> condicao) {
        List<T> resultado = new ArrayList<>();
        for (T entidade : origem) {
            if (condicao.test(entidade)) {
                resultado.add(entidade);
            }
        }
        return resultado;
    }
}
