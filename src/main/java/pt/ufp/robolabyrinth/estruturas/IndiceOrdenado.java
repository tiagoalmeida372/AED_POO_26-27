package pt.ufp.robolabyrinth.estruturas;

import edu.princeton.cs.algs4.RedBlackBST;
import edu.princeton.cs.algs4.SeparateChainingHashST;
import pt.ufp.robolabyrinth.modelo.Entidade;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * R3: índice ordenado por um atributo, sobre a {@code RedBlackBST} da algs4.
 * Inserir, remover e editar custam O(log n); um intervalo com k resultados percorre só essa parte da árvore.
 *
 * @param <V> tipo do atributo (Double, LocalDate, ...)
 * @param <T> tipo de entidade
 */
public class IndiceOrdenado<V extends Comparable<? super V>, T extends Entidade> {

    /** Nome do atributo, para mensagens. */
    private final String nome;

    /** Como se obtém o atributo a partir da entidade, por exemplo {@code Robo::getBateria}. */
    private final Function<? super T, V> atributo;

    /** Árvore balanceada, ordenada por atributo e ID. */
    private final RedBlackBST<ChaveComposta<V>, T> arvore = new RedBlackBST<>();

    /** ID para a chave com que a entidade foi inserida: permite encontrá-la mesmo que o atributo já tenha mudado. */
    private final SeparateChainingHashST<String, ChaveComposta<V>> chaves = new SeparateChainingHashST<>();

    /**
     * Cria um índice vazio.
     *
     * @param nome     nome do atributo
     * @param atributo função que lê o atributo
     */
    public IndiceOrdenado(String nome, Function<? super T, V> atributo) {
        this.nome = nome;
        this.atributo = atributo;
    }

    /**
     * Nome do atributo.
     *
     * @return nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * Insere uma entidade. Se já existir, fica reposicionada segundo o valor atual.
     *
     * @param entidade entidade a inserir
     */
    public void inserir(T entidade) {
        ChaveComposta<V> chave = ChaveComposta.de(atributo.apply(entidade), entidade.getId());
        remover(entidade.getId());
        arvore.put(chave, entidade);
        chaves.put(entidade.getId(), chave);
    }

    /**
     * Remove uma entidade.
     *
     * @param id ID a remover
     * @return a entidade removida, ou null se não existir
     */
    public T remover(String id) {
        ChaveComposta<V> chave = chaves.get(id);
        if (chave == null) {
            return null;
        }
        T entidade = arvore.get(chave);
        arvore.delete(chave);
        chaves.delete(id);
        return entidade;
    }

    /**
     * Edita uma entidade: sai da árvore, muda e volta a entrar no sítio certo.
     *
     * @param id        ID a editar
     * @param alteracao o que mudar
     * @return false se o ID não existir
     */
    public boolean editar(String id, Consumer<? super T> alteracao) {
        T entidade = remover(id);
        if (entidade == null) {
            return false;
        }
        try {
            alteracao.accept(entidade);
        } finally {
            inserir(entidade); // mesmo que a alteração falhe, a entidade não se perde
        }
        return true;
    }

    /**
     * Lista tudo por ordem crescente do atributo.
     *
     * @return nova lista ordenada
     */
    public List<T> listar() {
        return intervalo(null, null);
    }

    /**
     * Entidades com o atributo entre dois limites (inclusive), por ordem crescente.
     *
     * @param min mínimo, ou null para não limitar
     * @param max máximo, ou null para não limitar
     * @return nova lista ordenada
     */
    public List<T> intervalo(V min, V max) {
        List<T> lista = new ArrayList<>();
        if (arvore.isEmpty() || (min != null && max != null && min.compareTo(max) > 0)) {
            return lista;
        }
        ChaveComposta<V> de = min == null ? arvore.min() : ChaveComposta.inicio(min);
        ChaveComposta<V> ate = max == null ? arvore.max() : ChaveComposta.fim(max);
        for (ChaveComposta<V> chave : arvore.keys(de, ate)) {
            lista.add(arvore.get(chave));
        }
        return lista;
    }

    /**
     * Verifica se este mesmo objeto está no índice e na posição certa.
     *
     * @param entidade entidade a verificar
     * @return true se estiver tudo certo
     */
    public boolean estaCorreto(T entidade) {
        ChaveComposta<V> chave = chaves.get(entidade.getId());
        return chave != null && arvore.get(chave) == entidade
                && chave.equals(ChaveComposta.de(atributo.apply(entidade), entidade.getId()));
    }

    /**
     * Número de entidades.
     *
     * @return tamanho do índice
     */
    public int tamanho() {
        return arvore.size();
    }
}
