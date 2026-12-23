package pt.ufp.robolabyrinth.estruturas;

import edu.princeton.cs.algs4.SeparateChainingHashST;
import pt.ufp.robolabyrinth.modelo.Entidade;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * R2: tabela de símbolos sem ordem, ID para entidade, sobre a {@code SeparateChainingHashST} da algs4.
 * Inserir, procurar e remover custam O(1) em média; listar custa O(n).
 *
 * @param <T> tipo de entidade guardada
 */
public class TabelaHash<T extends Entidade> {

    /** Tabela de hash da algs4: a chave é o ID. */
    private final SeparateChainingHashST<String, T> st = new SeparateChainingHashST<>();

    /** Cria uma tabela vazia. */
    public TabelaHash() { }

    /**
     * Insere uma entidade nova.
     *
     * @param entidade entidade a inserir
     * @return false se o ID já existir (nada é alterado)
     */
    public boolean inserir(T entidade) {
        if (st.contains(entidade.getId())) {
            return false;
        }
        st.put(entidade.getId(), entidade);
        return true;
    }

    /**
     * Procura pelo ID.
     *
     * @param id ID a procurar
     * @return a entidade, ou null se não existir
     */
    public T obter(String id) {
        return st.get(id);
    }

    /**
     * Remove pelo ID.
     *
     * @param id ID a remover
     * @return a entidade removida, ou null se não existir
     */
    public T remover(String id) {
        T entidade = st.get(id);
        if (entidade != null) {
            st.delete(id);
        }
        return entidade;
    }

    /**
     * Edita a entidade com o ID indicado, sem criar outra.
     *
     * @param id        ID a editar
     * @param alteracao o que mudar, por exemplo {@code r -> r.setBateria(50)}
     * @return false se o ID não existir
     */
    public boolean editar(String id, Consumer<? super T> alteracao) {
        T entidade = st.get(id);
        if (entidade == null) {
            return false;
        }
        alteracao.accept(entidade);
        return true;
    }

    /**
     * Lista tudo, sem ordem garantida.
     *
     * @return nova lista com todas as entidades
     */
    public List<T> listar() {
        List<T> lista = new ArrayList<>();
        for (String id : st.keys()) {
            lista.add(st.get(id));
        }
        return lista;
    }

    /**
     * Número de entidades.
     *
     * @return tamanho da tabela
     */
    public int tamanho() {
        return st.size();
    }
}
